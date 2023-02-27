SUMMARY = "ADK software managers project"
SECTION = "base"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"
DEPENDS = "adk-config adk-utils adk-mediaplayer-lib glib-2.0 glibc libsystemdq adk-messages adk-message-service"

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"
FILESPATH:prepend = "${WORKSPACE}/vendor/qcom/opensource/adk-managers/:"

SRC_URI = "file://bt-manager/ \
           file://bt-manager.service \
           "

S = "${WORKDIR}/bt-manager/"

RDEPENDS:${PN} = "adk-mediaplayer-lib adk-messages adk-message-service"

inherit cmake pkgconfig systemd

do_install:append() {
    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/bt-manager.service ${D}${systemd_system_unitdir}
}

SYSTEMD_SERVICE:${PN} = " \
                         bt-manager.service \
                        "
