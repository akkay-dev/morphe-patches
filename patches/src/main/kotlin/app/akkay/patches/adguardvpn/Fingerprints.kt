package app.akkay.patches.adguardvpn

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

/**
 * Matches the AccountState.PaidCached singleton toString() in AdGuard VPN
 * (Ll/a$b; in 2.18.3).
 *
 * Used to dynamically resolve the PaidCached class descriptor, its superclass (the sealed
 * AccountState interface), and the singleton static field name.
 *
 * Smali anchor:
 *   const-string v0, "PaidCached"
 */
object AccountStatePaidCachedFingerprint : Fingerprint(
    name = "toString",
    accessFlags = listOf(AccessFlags.PUBLIC),
    returnType = "Ljava/lang/String;",
    parameters = emptyList(),
    strings = listOf("PaidCached"),
    custom = { _, classDef ->
        // Kotlin singleton pattern: one static field of the class's own type.
        classDef.staticFields.any { it.type == classDef.type }
    }
)

/**
 * Matches AccountStateManager.setCurrentState(Ll/a;)V in AdGuard VPN (Lj/e;->c(Ll/a;)V in 2.18.3).
 *
 * This is the sole mutator for the account state and emits the AccountStateChanged bus event.
 * It is the anchor used to resolve:
 *   - The declaring class Lj/e; (AccountStateManager).
 *   - The sealed state interface type (the method parameter).
 *   - The sibling getter method (same class, no params, same return type).
 *
 * Smali anchor:
 *   .registers 7
 *   const-string v4, "Account state changed, old: "
 */
object AccountStateSetterFingerprint : Fingerprint(
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "V",
    strings = listOf("Account state changed, old: ")
)

/**
 * Matches EventsManagerImpl.<init>(...) in AdGuard VPN (Ln0/u;-><init> in 2.18.3).
 *
 * This resolves the single telemetry implementation class whose four public interface
 * methods (a()V, b(...)V, c(...)V, d()V) own session start / session end / event dispatch /
 * page-view dispatch. The three thread-name strings only occur together in this constructor.
 *
 * Smali anchor:
 *   const-string p3, "events-manager"
 *   const-string p3, "events-sender"
 *   const-string p3, "event-properties"
 */
object EventsManagerImplCtorFingerprint : Fingerprint(
    name = "<init>",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.CONSTRUCTOR),
    returnType = "V",
    strings = listOf("events-manager", "events-sender", "event-properties")
)
