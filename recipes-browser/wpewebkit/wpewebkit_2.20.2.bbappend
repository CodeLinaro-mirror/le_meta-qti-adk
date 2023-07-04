# patches
FILESEXTRAPATHS:prepend := "${THISDIR}/files:"
SRC_URI:append = " \
  file://0001-compositor-timeout-increase.patch \
"

# set the configuration options, and build this version in preference
PACKAGECONFIG:pn-wpewebkit = "remote-inspector"
DEFAULT_PREFERENCE = "1"
