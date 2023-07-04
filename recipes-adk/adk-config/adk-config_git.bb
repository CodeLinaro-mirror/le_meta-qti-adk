SUMMARY = "QSAP command line config tool project"
SECTION = "examples"
LICENSE = "BSD-3-Clause"
DEPENDS = "sqlite3 json-c"

LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"

FILESPATH:prepend = "${WORKSPACE}/vendor/qcom/opensource/:"
SRC_URI = "file://adk-config/"
S = "${WORKDIR}/adk-config"

RDEPEND:${PN} = "sqlite3"

PACKAGES =+ "${PN}-lib"

FILES:${PN}-lib = "${libdir}/lib*.so*"
RRECOMMENDS:${PN}-lib = "${PN}"

inherit cmake pkgconfig
