FILESEXTRAPATHS:prepend := "${THISDIR}/gst-plugins-base:"

SRC_URI:append = " \
  file://0001-audioringbuffer-Don-t-calculate-bytes-per-sample-unl.patch \
  file://0002-audiobasesrc-Handle-capture-of-non-PCM-data.patch \
  file://0003-audioringbuffer-Add-support-for-IEC61937-payloaded-d.patch \
  file://0005-audio-channels-Add-a-number-of-auxiliary-channels.patch \
  file://0001-Adding-DSD-codec-type-in-GST_AUDIO_RING_BUFFER.patch \
  file://0001-fixing-gstaudioringbuffer-channel-issue-for-audio-x-.patch \
  file://0001-Suppress-received-more-decoded-frames-and-can-t-copy.patch \
"

PACKAGE_ARCH = "${MACHINE_ARCH}"
