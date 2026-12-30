package app.akkay.patches.adguardvpn

import app.akkay.patches.shared.Constants.COMPATIBILITY_ADGUARD_VPN
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch

@Suppress("unused")
val unlockPremiumPatch = patch(
    name = "Unlock Premium",
    description = "Forces the AdGuard VPN AccountStateManager to report the Unlimited (PaidCached) state so premium UI and feature gates stop asking for a subscription.",
    default = true
) {
    compatibleWith(COMPATIBILITY_ADGUARD_VPN)

    execute {
        // Resolve PaidCached (Ll/a$b;) dynamically via its Kotlin-generated toString() = "PaidCached".
        val paidCachedClass = AccountStatePaidCachedFingerprint.classDef
        val paidCachedType = paidCachedClass.type
        val paidCachedSingletonField = paidCachedClass.staticFields.firstOrNull {
            it.type == paidCachedType
        } ?: throw PatchException("PaidCached singleton field not found on $paidCachedType")

        // Resolve the sealed AccountState interface from PaidCached's superclass.
        val stateInterfaceType = paidCachedClass.superclass
            ?: throw PatchException("PaidCached class $paidCachedType has no superclass")

        // Resolve the AccountStateManager class from the setter fingerprint.
        val managerClass = AccountStateSetterFingerprint.classDef
        val setterMethod = AccountStateSetterFingerprint.method

        // The getter is the sole no-arg method on the manager that returns the sealed state type.
        val getterMethod = managerClass.methods.firstOrNull { method ->
            method.name != setterMethod.name &&
                method.returnType == stateInterfaceType &&
                method.parameterTypes.isEmpty()
        } ?: throw PatchException(
            "Account state getter not found on ${managerClass.type} (returning $stateInterfaceType)"
        )

        // Short-circuit the getter to always return the PaidCached singleton.
        getterMethod.addInstructions(
            0,
            """
                sget-object v0, $paidCachedType->${paidCachedSingletonField.name}:$paidCachedType
                return-object v0
            """.trimIndent()
        )
    }
}
