package app.akkay.patches.batteryguru

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

internal object BillingProviderClassFingerprint : Fingerprint(
    strings = listOf(
        "one_year_subscription",
        "one_month_subscription",
        "one_week_subscription"
    ),
    custom = { _, classDef ->
        classDef.fields.count { it.type == "Z" } >= 3
    }
)

internal object BillingWrapperClassFingerprint : Fingerprint(
    strings = listOf(
        "BillingClient already connected, running queries."
    )
)

object SubscriptionCheckFingerprint : Fingerprint(
    classFingerprint = BillingProviderClassFingerprint,
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = emptyList(),
    strings = listOf(
        "one_year_subscription",
        "one_month_subscription",
        "one_week_subscription"
    )
)

object PurchaseQueryFingerprint : Fingerprint(
    classFingerprint = BillingWrapperClassFingerprint,
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;")
)
