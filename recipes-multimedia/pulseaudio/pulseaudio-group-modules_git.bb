inherit cmake pkgconfig

SUMMARY = "PulseAudio Group Modules"
LICENSE = "LGPL-2.1-only"
LIC_FILES_CHKSUM = " \
    file://modules/module_group_manager.cc;beginline=8;endline=19;md5=d0bd90f3f6928bd591e708954b3f5fe1 \
    file://modules/pulsecore_config.h;beginline=4;endline=16;md5=4ce698c728a5da055b5ee727fad048ae \
    "
FILESPATH:prepend = "${WORKSPACE}/external/pulseaudio/src/modules/:"

SRC_URI = "\
    file://group-modules/ \
    "

S = "${WORKDIR}/group-modules"

DEPENDS = "pulseaudio adk-config adk-message-service"
RDEPENDS:${PN} += "pulseaudio-server adk-message-service"

EXTRA_OECMAKE += "-DCMAKE_SYSROOT=${RECIPE_SYSROOT}"

PACKAGES += "pulseaudio-group-null"

FILES:${PN} += "\
    ${libdir}/pulse*/modules/module*.so \
    "
FILES:pulseaudio-group-null = "\
    ${libdir}/pulse*/modules/libpulse*.so \
    "
