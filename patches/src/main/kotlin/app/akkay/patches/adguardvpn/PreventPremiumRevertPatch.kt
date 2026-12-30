package app.akkay.patches.adguardvpn

import app.akkay.patches.shared.Constants.COMPATIBILITY_ADGUARD_VPN
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch

@Suppress("unused")
val preventPremiumRevertPatch = patch(
    name = "Prevent Premium Revert",
    description = "Coerces every AccountStateManager state transition to the Unlimited (PaidCached) state, so backend token refreshes cannot flip the cached state back to Unpaid.",
    default = true
) {
    compatibleWith(COMPATIBILITY_ADGUARD_VPN)

    dependsOn(unlockPremiumPatch)

    execute {
        val paidCachedClass = AccountStatePaidCachedFingerprint.classDef
        val paidCachedType = paidCachedClass.type
        val paidCachedSingletonField = paidCachedClass.staticFields.firstOrNull {
            it.type == paidCachedType
        } ?: throw PatchException("PaidCached singleton field not found on $paidCachedType")

        // Replace the newState parameter (p1) with the PaidCached singleton at method entry,
        // so the rest of the setter (storage write, _currentState update, bus event) runs with
        // a Paid value regardless of what the backend handler passes in.
        AccountStateSetterFingerprint.method.addInstructions(
            0,
            "sget-object p1, $paidCachedType->${paidCachedSingletonField.name}:$paidCachedType"
        )
    }
}
