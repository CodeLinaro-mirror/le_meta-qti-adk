FILESEXTRAPATHS_prepend := "${THISDIR}/gst-plugins-base:"
SRC_URI_append = " \
  file://0001-audioringbuffer-Don-t-calculate-bytes-per-sample-unl.patch \
  file://0002-audiobasesrc-Handle-capture-of-non-PCM-data.patch \
  file://0003-audioringbuffer-Add-support-for-IEC61937-payloaded-d.patch \
"
