SUMMARY = "QSAP command line config tool project"
SECTION = "examples"
LICENSE = "BSD-3-Clause"
DEPENDS = "sqlite3 json-c"

FILESPATH_prepend = "${WORKSPACE}/vendor/qcom/opensource/:"
SRC_URI = "file://adk-config/"
S = "${WORKDIR}/adk-config"

RDEPEND_${PN} = "sqlite3"

PACKAGES =+ "${PN}-lib"

FILES_${PN}-lib = "${libdir}/lib*.so*"
RRECOMMENDS_${PN}-lib = "${PN}"

inherit cmake pkgconfig
