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
  file://f0bdec32c1e8c4d67b0a8a0414900f2e1061740c.patch \
  file://0001-add-support-to-set-prebuf-in-properties.patch \
  file://0008-pulse-Add-channel-mapping-for-newly-added-positions.patch \
  file://0001-gstreamer1.0-plugins-good-Adding-dsd-compressed-playback.patch \
  file://0001-pulse-Add-a-pulsedirectsrc-without-audioringbuffer.patch \
  file://0001-Adding-dsd-stream-native-playback-support-in-gst-pul.patch \
  file://0001-pulsedirectsrc-Support-added-to-handle-TTP.patch \
  file://0001-pulsedirectsink-Update-for-TTP-handling.patch \
  file://0001-pulsedirectsrc-Remove-300ms-dealy-added-to-offset-DS.patch \
  file://0001-pulsedirectsink-Check-stream-and-context-availabilit.patch \
  file://0001-pulsedirectsink-Keep-PA-buffer-attr-max-for-compress.patch \
  file://0001-pulsedirectsink-Fix-audio-glitches-when-you-do-pa_st.patch \
  file://0001-pulsedirectsrc-Fixed-fragsize-setting-on-PA-Buffer-A.patch \
  file://0001-pulsedirectsrc-Assign-first-timestamp-from-first-pee.patch \
  file://0001-pulsedirectsink-Render-buffers-relatively.patch \
  file://0001-Support-to-parse-MPEG2-AAC-Dual-Mono-Streams.patch \
  file://0001-Support-to-parse-MPEG4-AAC-Dual-Mono-Streams.patch \
  file://0001-aacparse-add-stream-switch-support.patch \
  file://0001-aacparse-enable-AAC-stream-switch-detection-in-the-l.patch \
  file://0001-pulsedirectsrc-Async-queue-to-collect-PA-Buffers.patch \
  file://0100-pulsedirect-add-trace-log.patch \
  file://0001-Support-for-DSD-to-fill-the-format-info-for-caps-neg.patch \
  file://0001-Avoiding-the-GST-task-deadlock-during-paused-to-read.patch \
  file://0001-adding-ttp-offset-handling-to-pulsedirectsink.patch \
  file://0001-Fix-to-handle-the-null-stream-before-flushing.patch \
  file://0001-context-null-check-added-at-gst_pulsedirectsrc_devic.patch \
  file://0001-pulsedirectsink-unref-the-split-buff-in-render.patch \
  file://0001-pulsedirectsrc-Fix-for-memory-leaks.patch \
  file://0001-pulsedirectsink-Fix-for-memory-leak.patch \
"

SRC_URI[pulsesink-null-caps.md5] = "9db41a6c98cb66a040bcbc5400beb94e"
SRC_URI[pulsesink-null-caps.sha256sum] = "0f3843f44389579121f1516d5c1b62a4665124531685cf853a978a155ffb7f12"
