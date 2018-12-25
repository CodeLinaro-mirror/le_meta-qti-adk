SUMMARY = "ADK Messages Library"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"

DEPENDS = "protobuf protobuf-native"

FILESEXTRAPATHS_prepend := "${THISDIR}/files:"
FILESPATH_prepend = "${WORKSPACE}/:"

SRC_URI = "file://vendor/qcom/opensource/adk-message-lib/adk-messages/ "

SRC_DIR = "${WORKSPACE}/vendor/qcom/opensource/adk-message-lib/adk-messages"
S = "${WORKDIR}/vendor/qcom/opensource/adk-message-lib/adk-messages/"

RDEPENDS_${PN} = "protobuf"

SOLIBS = ".so"
FILES_SOLIBSDEV = ""

do_compile_append() {
    ${SRC_DIR}/process_proto.sh ${SRC_DIR}/adk_message ${SRC_DIR}/messages
}

PYTHON_MESSAGE_LIB="messages_python"
FILES_${PN} += "${userfsdatadir}/${PYTHON_MESSAGE_LIB}/*"

do_install_append() {
    install -d ${D}${userfsdatadir}/${PYTHON_MESSAGE_LIB}
    cp -r ${SRC_DIR}/messages_python/* ${D}${userfsdatadir}/${PYTHON_MESSAGE_LIB}/
}

inherit cmake pkgconfig systemd

