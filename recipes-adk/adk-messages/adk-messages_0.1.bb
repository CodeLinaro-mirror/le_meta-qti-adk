SUMMARY = "ADK Messages Library"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"

DEPENDS = "protobuf-3.3.0 protobuf-3.3.0-native"

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"
FILESPATH:prepend = "${WORKSPACE}/:"

SRC_URI = "file://vendor/qcom/opensource/adk-message-lib/adk-messages/ "

SRC_DIR = "${WORKSPACE}/vendor/qcom/opensource/adk-message-lib/adk-messages"
S = "${WORKDIR}/vendor/qcom/opensource/adk-message-lib/adk-messages/"

RDEPENDS:${PN} = "protobuf-3.3.0"

SOLIBS = ".so"
FILES_SOLIBSDEV = ""

inherit cmake pkgconfig systemd

