FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SILEX_SUFFIX="silex-patched"

PATCHTOOL ="git"

kernel_do_configure:append() {
    cd ${S}
   	git config user.email "developer@developer.com"
   	git config user.name "developer"
    CURRENT_TAG=$(git describe --tags --always --abbrev=0 2>/dev/null || echo "unknown")
    git tag -a "${CURRENT_TAG}-${SILEX_SUFFIX}" -m "${CURRENT_TAG}"
}

SRC_URI += " \
	file://0001-Silex-add-cfg80211_channel_switch_update_channel.patch \
	file://0002-Silex-cfg80211-add-iw-command-like-radartool.patch \
	file://0003-Silex-cfg80211-fix-power-save-for-qca9377-radio-modu.patch \
	file://0004-cfg80211-Miscellenous-changes-for-bringing-up-cld-2..patch \
	file://0005-cfg80211-Add-macros-to-indicate-backport-support-for.patch \
	file://0006-sae.patch \
	file://0007-cfg80211-delete-default-sforshee.hex-for-regulatory..patch \
	file://0008-cfg80211-add-regulatory-certificate-from-silex.patch \
	file://0009-ieee80211-Add-INVALID_PMKID-status-code.patch \
"


