inherit cmake pkgconfig systemd

SUMMARY = "PulseaudioEffects"
LICENSE = "LGPL-2.1-only"
LIC_FILES_CHKSUM = "file://${WORKSPACE}/external/pulseaudio/src/modules/filter-module/src/module-filter-sink.c;endline=21;md5=5238a62243554deed3f9e0ebb69d8e09 \
                    file://${WORKSPACE}/external/pulseaudio/src/modules/filter-module/src/inc/module-filter-sink.h;endline=21;md5=5238a62243554deed3f9e0ebb69d8e09 \
                   "

FILESPATH:prepend = "${WORKSPACE}/external/pulseaudio/src/modules:"
SRC_URI = "\
    file://filter-module/ \
    "

S = "${WORKDIR}/filter-module/"

DEPENDS = "adk-ipc pulseaudio glib-2.0 gstreamer1.0 libcgroup gstreamer1.0-plugins-base"

do_install:append() {
    rm -rf ${D}/usr/pkgconfig
    rm ${D}/usr/lib/libdbus_audiorate.pc
}

FILES_SOLIBSDEV = ""
FILES:${PN} += "${libdir}/pulse-12.2/modules/*.so"
FILES:${PN} += "${libdir}/*.so"
