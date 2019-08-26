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
  file://0001-pulsedirectsink_1.14.4.patch \
  https://gitlab.freedesktop.org/gstreamer/gst-plugins-good/commit/f0bdec32c1e8c4d67b0a8a0414900f2e1061740c.patch;name=pulsesink-null-caps \
  file://0001-add-support-to-set-prebuf-in-properties.patch \
"

SRC_URI[pulsesink-null-caps.md5] = "604b77ff707b0c36591b9955d868080f"
SRC_URI[pulsesink-null-caps.sha256sum] = "cbfad69cabe87816c6e1de153654a785a5a6b42e61f98a11e26de125f4cf2552"
