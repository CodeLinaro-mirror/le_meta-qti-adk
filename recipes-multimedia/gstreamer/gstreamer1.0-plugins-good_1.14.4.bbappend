FILESEXTRAPATHS_prepend := "${THISDIR}/gst-plugins-good:"

include gst-plugins-good/${BASEMACHINE}.inc

PACKAGE_ARCH = "${MACHINE_ARCH}"
