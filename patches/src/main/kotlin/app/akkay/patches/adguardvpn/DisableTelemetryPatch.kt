package app.akkay.patches.adguardvpn

import app.akkay.patches.shared.Constants.COMPATIBILITY_ADGUARD_VPN
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import com.android.tools.smali.dexlib2.AccessFlags

@Suppress("unused")
val disableTelemetryPatch = patch(
    name = "Disable Telemetry",
    description = "Short-circuits the AdGuard VPN EventsManager so analytics events, page views, session start, and crash-report-tagged events never leave the device.",
    default = true
) {
    compatibleWith(COMPATIBILITY_ADGUARD_VPN)

    execute {
        val eventsManagerClass = EventsManagerImplCtorFingerprint.classDef

        // The four EventsManager interface methods are the only non-final, non-static, non-synthetic
        // public void-returning methods on this class (sessionStart, sessionEnd, sendEvent, sendPageView).
        val targetMethods = eventsManagerClass.methods.filter { method ->
            method.name != "<init>" &&
                method.name != "<clinit>" &&
                method.returnType == "V" &&
                method.accessFlags == AccessFlags.PUBLIC.value
        }

        if (targetMethods.size != 4) {
            throw PatchException(
                "Expected 4 EventsManager interface methods on ${eventsManagerClass.type}, found ${targetMethods.size}"
            )
        }

        targetMethods.forEach { method ->
            method.addInstructions(0, "return-void")
        }
    }
}
