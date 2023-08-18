FILESEXTRAPATHS:prepend := "${THISDIR}/gst:"

#TO-DO
#below patch adds trace_log.h, .c file which are used by pulsedirectsink and pulsedirectsrc plugins
#Functionality wise, this is needed for getting traces for TTP graph for debugging
#SRC_URI:append = " \
#  file://0001-add_trace_log.patch \
#"

PACKAGE_ARCH = "${MACHINE_ARCH}"
