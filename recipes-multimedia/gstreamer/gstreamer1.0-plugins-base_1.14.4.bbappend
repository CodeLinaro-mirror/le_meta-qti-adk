FILESEXTRAPATHS_prepend := "${THISDIR}/gst-plugins-base:"
SRC_URI_append = " \
  file://0001-audioringbuffer-Don-t-calculate-bytes-per-sample-unl.patch \
  file://0002-audiobasesrc-Handle-capture-of-non-PCM-data.patch \
  file://0003-audioringbuffer-Add-support-for-IEC61937-payloaded-d.patch \
  https://gitlab.freedesktop.org/gstreamer/gst-plugins-base/commit/5767d65321ce34daeaf6a63d757390b80d44f8c2.patch;name=he-aac-rate-fix \
  file://0005-audio-channels-Add-a-number-of-auxiliary-channels.patch \
"

SRC_URI[he-aac-rate-fix.md5sum] = "204111a4f2a5cfd5c36bdb65ceeb14c0"
SRC_URI[he-aac-rate-fix.sha256sum] = "f6a22569f460a9efcc67822a5078f32cdbf89cd76e58026b85be185398ca798f"
