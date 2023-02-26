FILESEXTRAPATHS:prepend := "${THISDIR}/gst:"

SRC_URI:append = " \
  file://0001-add_trace_log.patch \
"

PACKAGE_ARCH = "${MACHINE_ARCH}"
