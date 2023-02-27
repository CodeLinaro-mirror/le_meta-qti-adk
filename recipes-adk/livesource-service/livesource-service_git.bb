SUMMARY = "ADK software managers project"
SECTION = "base"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"
DEPENDS = "adk-config adk-utils adk-mediaplayer-lib libsystemdq"

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"
FILESPATH:prepend = "${WORKSPACE}/vendor/qcom/opensource/adk-managers/:"

SRC_URI = "\
    file://livesource-service/ \
    file://livesource-service.service \
    "

S = "${WORKDIR}/livesource-service/"

RDEPENDS:${PN} = "adk-mediaplayer-lib"

inherit cmake pkgconfig systemd

do_install:append() {
    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/livesource-service.service ${D}${systemd_system_unitdir}
}

SYSTEMD_SERVICE:${PN} = " \
    livesource-service.service \
    "
