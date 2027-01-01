# Patches

> Generated from `patches-list.json` — **v1.5.0-dev.1** (`dev`) · **15 patches** across **7 apps** · back to [README](README.md)

---

## AdGuard (com.adguard.android)

**Supported versions:** `4.17.0`

| Patch | Details |
|---|---|
| **Disable Update Check** | Disables periodic app update checking while keeping filter, DNS, and other background updates intact. |
| **Unlock Lifetime Premium** | Unlocks AdGuard Lifetime Premium license status across all features without contacting the license backend. |

---

## AdGuard TV (Android TV) (com.adguard.android)

**Supported versions:** `4.16.2`

| Patch | Details |
|---|---|
| **Disable Update Check** | Disables periodic app update checking while keeping filter, DNS, and other background updates intact. |
| **Unlock Lifetime Premium** | Unlocks AdGuard Lifetime Premium license status across all features without contacting the license backend. |

---

## AdGuard VPN (com.adguard.vpn)

**Supported versions:** `2.18.3`

| Patch | Details |
|---|---|
| **Disable Telemetry** | Short-circuits the AdGuard VPN EventsManager so analytics events, page views, session start, and crash-report-tagged events never leave the device. |
| **Prevent Premium Revert** | Coerces every AccountStateManager state transition to the Unlimited (PaidCached) state, so backend token refreshes cannot flip the cached state back to Unpaid. |
| **Unlock Premium** | Forces the AdGuard VPN AccountStateManager to report the Unlimited (PaidCached) state so premium UI and feature gates stop asking for a subscription. |

---

## Battery Guru (com.paget96.batteryguru)

**Supported versions:** `2.5.1.5` `2.5.1.1`

| Patch | Details |
|---|---|
| **Unlock Premium** | Unlocks premium subscription features and automatically disables advertisements. |

---

## ES File Explorer (com.estrongs.android.pop)

**Supported versions:** `4.4.3.9`

| Patch | Details |
|---|---|
| **Unlock VIP &amp; Remove Ads** | Unlocks all VIP features (duplicate file cleaner, multi-window, cloud backup) and suppresses advertisements and purchase prompts. |

---

## File Manager Plus (com.alphainventor.filemanager)

**Supported versions:** `3.8.6`

| Patch | Details |
|---|---|
| **Disable Telemetry** | Disables Firebase Analytics, Crashlytics, Sessions, Remote Config, usage diagnostics, and identifier tracking permissions. |
| **Unlock Premium** | Unlocks lifetime Premium features (dark theme, ad removal), skips Google Play Billing in PaymentActivity and at startup, disables Google UMP consent, and strips AdMob and AdServices manifest components. |

---

## SAI (com.mtv.sai)

**Supported versions:** `2.4.3`

| Patch | Details |
|---|---|
| **Disable License Check** | Disables Google Play Pairip license verification so the patched app runs without Play Store install checks. |
| **Disable Telemetry** | Disables OneSignal, Firebase Analytics, Firebase Crashlytics, Firebase Sessions, and identifier tracking permissions. |
| **Remove Ads** | Removes banner, native, and rewarded ads, disables Google Mobile Ads SDK initialization, and suppresses UMP consent prompts. |
| **Unlock Lifetime Subscription** | Unlocks SAI Lifetime subscription status across all features and settings without contacting RevenueCat. |

---
