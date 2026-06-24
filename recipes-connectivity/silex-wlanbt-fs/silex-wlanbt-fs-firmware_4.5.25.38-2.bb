DESCRIPTION = "Add package silex-wlanbt-fs-firmware for F&S boards"
LICENSE = "CLOSED"

inherit module-base systemd

SRC_URI = " \
		   ${FUS_MIRROR}/Silex/silex-wlanbt-fs-firmware-v${PV}.tar.bz2 \
		   file://S02silex \
		   file://silex-mac.service \
		 "
SRC_URI[sha256sum] = "aeb8310d450b01ed0b6767383153a432ed8e439818f269bc933e14be809b7438"

SILEX = "${WORKDIR}/silex-wlanbt-fs-firmware-v${PV}"


SYSTEMD_AUTO_ENABLE = "enable"
SYSTEMD_SERVICE:${PN} = "silex-mac.service"

SILEX_WLAN_REGDOM ??="DE"

# recipe fus-silex may installed after wpa-supplicant and hostapd are already
# installed. The reason is fus-silex overwrites some binarys of wpa-supplicant
# and hostapd so this recipes must be installed before fus-silex installed.
RDEPENDS:${PN} += "wpa-supplicant hostapd"

do_install() {

# install firmware
	install -d ${D}/run/
	install -d ${D}/${libdir}/firmware/
	install -d ${D}/${libdir}/firmware/wlan
	install -d ${D}/${systemd_unitdir}/system
	install -d ${D}/${sysconfdir}/modprobe.d/

    cp -r ${SILEX}/firmware/* ${D}/${libdir}/firmware/
	ln -r -s ${D}/${libdir}/firmware/qca/rampatch_tlv_tf_1.1.tlv ${D}/${libdir}/firmware/qca/tfbtfw11.tlv
	ln -r -s ${D}/${libdir}/firmware/qca/nvm_tlv_tf_1.1.bin ${D}/${libdir}/firmware/qca/tfbtnv11.bin

	install -m 0755 ${WORKDIR}/S02silex ${D}/${libdir}/firmware/wlan
	ln -f -s /run/Silex-MAC ${D}/${libdir}/firmware/wlan/wlan_mac.bin
	install -m 0644 ${WORKDIR}/silex-mac.service ${D}/${systemd_unitdir}/system

	echo "options cfg80211 ieee80211_regdom=${SILEX_WLAN_REGDOM}" > ${D}/${sysconfdir}/modprobe.d/wlan.conf
	chmod 644 ${D}/${sysconfdir}/modprobe.d/wlan.conf

}

RPROVIDES:${PN} += " wireless-regdb wireless-regdb-static"

FILES:${PN} += "run/"
FILES:${PN} += "${libdir}/firmware/"
FILES:${PN} += "${libdir}/firmware/S02silex"
FILES:${PN} += "${systemd_unitdir}/system/silex-mac.service"
FILES:${PN} += "${sysconfdir}/modprobe.d/wlan.conf"

