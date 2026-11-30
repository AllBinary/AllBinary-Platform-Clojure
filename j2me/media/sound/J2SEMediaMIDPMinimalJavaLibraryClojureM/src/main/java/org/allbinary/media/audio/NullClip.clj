;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
;;  
;; By agreeing to this license you and any business entity you represent are 
;; legally bound to the AllBinary Open License Version 1 legal agreement. 
;;  
;; You may obtain the AllBinary Open License Version 1 legal agreement from 
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
;;  
;; Created By: Travis Berthelot 
;;   
;; Generated Code Do Not Modify
;; package org.allbinary.media.audio

(ns NullClip)

(JR/register 'NullClip nil '[javax.sound.sampled.Clip])

(def jsv_NULL_CONTROL (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_CONTROL [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_CONTROL)
(defn jstatic_set_NULL_CONTROL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_CONTROL v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_CONTROL (NullJ2SEControl/jnew_1 javax.sound.sampled.BooleanControl$Type/MUTE))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'NullClip)] (jinit_0 o) o))

    
(defn jm_open_4 [this p_format p_data p_offset p_bufferSize]
  (let [ l_format (volatile! p_format) l_data (volatile! p_data) l_offset (volatile! p_offset) l_bufferSize (volatile! p_bufferSize)]
        nil))

    
(defn jm_open_1 [this p_stream]
  (let [ l_stream (volatile! p_stream)]
        nil))

    
(defn jm_getFrameLength_0 [this]
  (let []
        0))

    
(defn jm_getMicrosecondLength_0 [this]
  (let []
        0))

    
(defn jm_setFramePosition_1 [this p_frames]
  (let [ l_frames (volatile! p_frames)]
        nil))

    
(defn jm_setMicrosecondPosition_1 [this p_microseconds]
  (let [ l_microseconds (volatile! p_microseconds)]
        nil))

    
(defn jm_setLoopPoints_2 [this p_start p_end]
  (let [ l_start (volatile! p_start) l_end (volatile! p_end)]
        nil))

    
(defn jm_loop_1 [this p_count]
  (let [ l_count (volatile! p_count)]
        nil))

    
(defn jm_drain_0 [this]
  (let []
        nil))

    
(defn jm_flush_0 [this]
  (let []
        nil))

    
(defn jm_start_0 [this]
  (let []
        nil))

    
(defn jm_stop_0 [this]
  (let []
        nil))

    
(defn jm_isRunning_0 [this]
  (let []
        false))

    
(defn jm_isActive_0 [this]
  (let []
        false))

    
(defn jm_getFormat_0 [this]
  (let []
        (JR/sget 'NullAudioFormat "NULL_AUDIO_FORMAT")))

    
(defn jm_getBufferSize_0 [this]
  (let []
        0))

    
(defn jm_available_0 [this]
  (let []
        0))

    
(defn jm_getFramePosition_0 [this]
  (let []
        0))

    
(defn jm_getLongFramePosition_0 [this]
  (let []
        0))

    
(defn jm_getMicrosecondPosition_0 [this]
  (let []
        0))

    
(defn jm_getLevel_0 [this]
  (let []
        0.0))

    
(defn jm_getLineInfo_0 [this]
  (let []
        (new javax.sound.sampled.DataLine.Info (JR/class-name this) (JR/sget 'NullAudioFormat "NULL_AUDIO_FORMAT"))))

    
(defn jm_open_0 [this]
  (let []
        nil))

    
(defn jm_close_0 [this]
  (let []
        nil))

    
(defn jm_isOpen_0 [this]
  (let []
        false))

    
(defn jm_getControls_0 [this]
  (let []
        (JR/anew "Object" 1 0)))

    
(defn jm_isControlSupported_1 [this p_control]
  (let [ l_control (volatile! p_control)]
        false))

    
(defn jm_getControl_1 [this p_control]
  (let [ l_control (volatile! p_control)]
        (NullClip/jstatic_NULL_CONTROL)))

    
(defn jm_addLineListener_1 [this p_listener]
  (let [ l_listener (volatile! p_listener)]
        nil))

    
(defn jm_removeLineListener_1 [this p_listener]
  (let [ l_listener (volatile! p_listener)]
        nil))



