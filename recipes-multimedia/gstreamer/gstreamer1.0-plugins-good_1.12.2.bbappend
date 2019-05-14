PACKAGECONFIG_append = " pulseaudio"

FILESEXTRAPATHS_prepend := "${THISDIR}/gst-plugins-good:"
SRC_URI_append = " \
  file://0001-pulse-Fix-format-info-to-caps-conversion-for-PCM.patch \
  file://0002-pulsesrc-Move-to-extended-stream-API.patch \
  file://0003-pulsesrc-Add-support-for-passthrough-capture.patch \
  file://0004-WIP-pulsesrc-Add-support-for-IEC61937-capture.patch \
  file://0001-pulse-Add-the-ability-to-set-stream-flags-on-pulsesi.patch \
  file://0006-pulse-Add-channel-mapping-for-newly-added-positions.patch \
  file://0007-pulse-Add-support-for-auxiliary-channel-positions.patch \
  file://0001-pulsedirectsink.patch \
  https://gitlab.freedesktop.org/gstreamer/gst-plugins-good/commit/f0bdec32c1e8c4d67b0a8a0414900f2e1061740c.patch;name=pulsesink-null-caps \
  file://0001-add-support-to-set-prebuf-in-properties.patch \
  file://0008-pulse-Add-channel-mapping-for-newly-added-positions.patch \
"

SRC_URI[pulsesink-null-caps.md5] = "81a7c1d4f04d0119865ba3ac223261e7"
SRC_URI[pulsesink-null-caps.sha256sum] = "c51ddb28adeefd9d73d4a75bb2f7e2d1d2d4beecd9887e3ba0129a46b44252d4"
