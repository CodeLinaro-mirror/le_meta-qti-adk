FILESEXTRAPATHS_prepend := "${THISDIR}/gst:"

include gst/${BASEMACHINE}.inc

PACKAGE_ARCH = "${MACHINE_ARCH}"
