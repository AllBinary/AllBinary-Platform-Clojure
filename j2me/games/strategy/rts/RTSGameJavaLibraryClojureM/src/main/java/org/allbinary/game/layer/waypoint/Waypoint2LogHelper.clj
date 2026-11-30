;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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
;; package org.allbinary.game.layer.waypoint

(ns Waypoint2LogHelper)

(JR/register 'Waypoint2LogHelper nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (Waypoint2LogHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'Waypoint2LogHelper)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (Waypoint2LogHelper/jstatic_instance)))

    
(defn jm_initRange_3 [this p_associatedAdvancedRTSGameLayer p_closeRange p_sensorRange]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_closeRange (volatile! p_closeRange) l_sensorRange (volatile! p_sensorRange)]
        nil))

    
(defn jm_processPossibleTarget_6 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_layerInterface p_anotherTargetDistance p_isShorterThanCurrentTargetDistance p_isCurrentTargetDestroyed]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2) l_layerInterface (volatile! p_layerInterface) l_anotherTargetDistance (volatile! p_anotherTargetDistance) l_isShorterThanCurrentTargetDistance (volatile! p_isShorterThanCurrentTargetDistance) l_isCurrentTargetDestroyed (volatile! p_isCurrentTargetDestroyed)]
        nil))

    
(defn jm_processSetTarget_4 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_layerInterface p_anotherTargetDistance]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2) l_layerInterface (volatile! p_layerInterface) l_anotherTargetDistance (volatile! p_anotherTargetDistance)]
        nil))

    
(defn jm_processPossibleTargetCloser_4 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_layerInterface p_anotherTargetDistance]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2) l_layerInterface (volatile! p_layerInterface) l_anotherTargetDistance (volatile! p_anotherTargetDistance)]
        nil))

    
(defn jm_setTarget_4 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_layerInterface p_anotherTargetDistance]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2) l_layerInterface (volatile! p_layerInterface) l_anotherTargetDistance (volatile! p_anotherTargetDistance)]
        nil))

    
(defn jm_setTargetPath_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))

    
(defn jm_setTargetPathIgnoreNewPath_2 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2)]
        nil))

    
(defn jm_processWaypoint_4 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_targetLayer p_size]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2) l_targetLayer (volatile! p_targetLayer) l_size (volatile! p_size)]
        nil))

    
(defn jm_processWaypointTracked_2 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2)]
        nil))

    
(defn jm_processWaypointTrackedVisit_2 [this p_associatedAdvancedRTSGameLayer p_geographicMapCellPosition]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        nil))

    
(defn jm_processWaypointTrackedWithoutProgress_2 [this p_associatedAdvancedRTSGameLayer p_reason]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_reason (volatile! p_reason)]
        nil))

    
(defn jm_wander_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))

    
(defn jm_targetDestroyed_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))

    
(defn jm_processTargeting_3 [this p_associatedAdvancedRTSGameLayer p_dx p_dy]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_dx (volatile! p_dx) l_dy (volatile! p_dy)]
        nil))

    
(defn jm_processTargetingNonWayPoint_3 [this p_associatedAdvancedRTSGameLayer p_dx p_dy]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_dx (volatile! p_dx) l_dy (volatile! p_dy)]
        nil))

    
(defn jm_removeWaypoint_4 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_waypointLayer p_reason]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2) l_waypointLayer (volatile! p_waypointLayer) l_reason (volatile! p_reason)]
        nil))

    
(defn jm_removeWaypointList_3 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_list]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2) l_list (volatile! p_list)]
        nil))

    
(defn jm_removeWaypointClear_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))

    
(defn jm_clearTarget_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))

    
(defn jm_addWaypointFromUser_2 [this p_associatedAdvancedRTSGameLayer p_advancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_advancedRTSGameLayer (volatile! p_advancedRTSGameLayer)]
        nil))

    
(defn jm_targetMovedSoRetarget_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))



