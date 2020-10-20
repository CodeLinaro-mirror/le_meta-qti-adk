FILESEXTRAPATHS_prepend := "${THISDIR}/gst-plugins-base:"

include gst-plugins-base/${BASEMACHINE}.inc

PACKAGE_ARCH = "${MACHINE_ARCH}"
