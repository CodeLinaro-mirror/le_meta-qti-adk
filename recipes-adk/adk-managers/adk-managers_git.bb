SUMMARY = "ADK software managers project"
SECTION = "base"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"
DEPENDS = "adk-utils adk-config adk-ipc data dsutils qmi qmi-framework libnl pulseaudio adk-mediaplayer-lib pa-qti-effect sqlite3-native gtest"
# The following dependencies are to fix the compilation when using the prebuilt
# version of "data" (missing header, missing libraries), likely caused by a bug
# in the way tasks dependencies are computed by bitbake when using a prebuilt
# package, like its dependencies are not correctly inherited/computed.
DEPENDS += "common configdb xmllib diag time-genoff adk-messages adk-message-service quartz-host liblog"

FILESEXTRAPATHS_prepend := "${THISDIR}/files:"
FILESPATH_prepend = "${WORKSPACE}/vendor/qcom/opensource/:"

SRC_URI = "file://adk-managers/ \
           file://connectivity-manager.service \
           file://button-manager.service \
           file://led-manager.service \
           file://rules-manager.service \
           file://audio-manager.service \
           file://hdmi-player.service \
           file://spdif-player.service \
           file://audio-manager.conf \
           file://hdmi-port-enable.service \
           file://system-manager.service \
           "

S = "${WORKDIR}/adk-managers"

RDEPENDS_${PN} = "data dsutils qmi qmi-framework libnl lighttpd lighttpd-module-rewrite pulseaudio adk-mediaplayer-lib adk-messages adk-message-service "

# BT-daemon is added to RDEPENDS if BT control feature is enabled in Connectivity Manager
CONNECTIVITY_MANAGER_BT_CONTROL_ENABLED ??= "ON"
RDEPENDS_${PN} += "${@ 'btdaemon' if d.getVar('CONNECTIVITY_MANAGER_BT_CONTROL_ENABLED') == "ON" else ''}"

CONNECTIVITY_MANAGER_ENABLE_ZIGBEE_CONTROL ??= "ON"
RDEPENDS_${PN} += "${@ 'quartz-host quartz-host-lib' if d.getVar('CONNECTIVITY_MANAGER_ENABLE_ZIGBEE_CONTROL') == "ON" else ''}"

EXTRA_OECMAKE = " \
                 -DCONFIG_SYSTEM_DB="/data/adk.system.db" \
                 -DCONFIG_RULES_DB="/data/adk.rules.db" \
                 -DCONFIG_AUDIO_DB="/data/adk.audiomanager.db" \
                 -DCONFIG_CORE_DB="/data/adk.core.db" \
                 -DCONFIG_BUTTON_DB="/data/adk.button.db" \
                 -DCONFIG_CONNECTIVITY_WIFI_DB="/data/adk.connectivity.wifi.db" \
                 -DCONFIG_CONNECTIVITY_BT_DB="/data/adk.connectivity.bt.db" \
                 -DCONFIG_CONNECTIVITY_STATES_DB="/data/adk.connectivity.states.db" \
                 -DCONFIG_CONNECTIVITY_ZIGBEE_DB="/data/adk.connectivity.zigbee.db" \
                 -DCONFIG_DEVICE_DB="/data/adk.device.db" \
                 -DCONFIG_LED_DB="/data/adk.led.db" \
                 -DWITH_CONNECTIVITY_MANAGER=ON \
                 -DWITH_CONNECTIVITY_MANAGER_BT_CONTROL=${CONNECTIVITY_MANAGER_BT_CONTROL_ENABLED} \
                 -DWITH_CONNECTIVITY_MANAGER_ZIGBEE_CONTROL=${CONNECTIVITY_MANAGER_ENABLE_ZIGBEE_CONTROL} \
                 -DWITH_TESTS=OFF \
                "
TARGET_CPPFLAGS += " \
                    -I${STAGING_INCDIR}/dsutils \
                    -I${STAGING_INCDIR}/qmi \
                    -I${STAGING_INCDIR}/qmi-framework \
                    -I${STAGING_INCDIR}/libnl3 \
                   "

inherit cmake pkgconfig systemd

do_install_append() {
    install -d ${D}${base_sbindir}
    install -m 0755 ${S}/connectivity-manager/src/wifi-control/adk_wifi_config_update ${D}${base_sbindir}
    install -m 0755 ${S}/connectivity-manager/src/wifi-control/adk_wifi_wpa_supplicant_update ${D}${base_sbindir}

    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/connectivity-manager.service ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/button-manager.service ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/led-manager.service ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/rules-manager.service ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/audio-manager.service ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/hdmi-player.service ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/spdif-player.service ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/hdmi-port-enable.service ${D}${systemd_system_unitdir}

    install -d ${D}/${sysconfdir}/dbus-1/system.d/
    install -m 0644 ${WORKDIR}/audio-manager.conf ${D}${sysconfdir}/dbus-1/system.d/
    install -m 0644 ${WORKDIR}/system-manager.service ${D}${systemd_system_unitdir}
}

SYSTEMD_SERVICE_${PN} = " \
                         connectivity-manager.service \
                         button-manager.service \
                         led-manager.service \
                         rules-manager.service \
                         audio-manager.service \
                         hdmi-player.service \
                         spdif-player.service \
                         hdmi-port-enable.service \
                         system-manager.service \
                        "

# display-manager is optional on some targets.
include ${BASEMACHINE}/${MACHINE}-display-manager.inc
