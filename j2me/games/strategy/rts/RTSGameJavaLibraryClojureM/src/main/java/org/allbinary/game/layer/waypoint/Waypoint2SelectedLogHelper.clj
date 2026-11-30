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

(ns Waypoint2SelectedLogHelper)

(JR/register 'Waypoint2SelectedLogHelper 'Waypoint2LogHelper '[])

(def jsv_instanceC (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instanceC [] (JR/ensure-init jclinit-state jclinit) @jsv_instanceC)
(defn jstatic_set_instanceC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instanceC v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instanceC (Waypoint2SelectedLogHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonSeps nil)
  (JR/fdefault this :positionStrings nil)
  (JR/fdefault this :stringUtil nil)
  (JR/fdefault this :ENEMY_POSSIBLE_TARGET nil)
  (JR/fdefault this :CLOSE_RANGE nil)
  (JR/fdefault this :SENSOR_RANGE nil)
  (JR/fdefault this :ONLY_TARGETS nil)
  (JR/fdefault this :SHORTER_THAN_CURRENT_TARGET_DISTANCE nil)
  (JR/fdefault this :CURRENT_TARGET_DESTROYED nil)
  (JR/fdefault this :CURRENT_TARGET_NOT_AVAILABLE nil)
  (JR/fdefault this :PROCESS_POSSIBLE_TARGET nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
    (JR/fset this :positionStrings (JR/scall 'PositionStrings :jm_getInstance_0))
    (JR/fset this :stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
    (JR/fset this :ENEMY_POSSIBLE_TARGET " Enemy Possible Target: ")
    (JR/fset this :CLOSE_RANGE "closeRange: ")
    (JR/fset this :SENSOR_RANGE " sensorRange: ")
    (JR/fset this :ONLY_TARGETS " Only Targets: ")
    (JR/fset this :SHORTER_THAN_CURRENT_TARGET_DISTANCE " isShorterThanCurrentTargetDistance: ")
    (JR/fset this :CURRENT_TARGET_DESTROYED " isCurrentTargetDestroyed: ")
    (JR/fset this :CURRENT_TARGET_NOT_AVAILABLE " isCurrentTargetNotAvailable: ")
    (JR/fset this :PROCESS_POSSIBLE_TARGET "selected: processPossibleTarget1")
  this)

(defn jinit_0 [this]
  (Waypoint2LogHelper/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'Waypoint2SelectedLogHelper)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (Waypoint2SelectedLogHelper/jstatic_instanceC)))

    
(defn jm_initRange_3 [this p_associatedAdvancedRTSGameLayer p_closeRange p_sensorRange]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_closeRange (volatile! p_closeRange) l_sensorRange (volatile! p_sensorRange) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :CLOSE_RANGE))
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_closeRange)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :SENSOR_RANGE))
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_sensorRange)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: initRange")))

    
(defn jm_processPossibleTarget_6 [this p_associatedAdvancedRTSGameLayer p_waypointBehaviorBase p_layerInterface p_anotherTargetDistance p_isShorterThanCurrentTargetDistance p_isCurrentTargetDestroyed]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_waypointBehaviorBase (volatile! p_waypointBehaviorBase) l_layerInterface (volatile! p_layerInterface) l_anotherTargetDistance (volatile! p_anotherTargetDistance) l_isShorterThanCurrentTargetDistance (volatile! p_isShorterThanCurrentTargetDistance) l_isCurrentTargetDestroyed (volatile! p_isCurrentTargetDestroyed) l_stringBuffer (volatile! nil)]
        (if (and (JR/invoke @l_waypointBehaviorBase :jm_isWaypointListEmptyOrOnlyTargets_0) (JR/invoke @l_waypointBehaviorBase :jm_isInSensorRange_2 @l_layerInterface @l_anotherTargetDistance))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :ONLY_TARGETS))
            (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke @l_waypointBehaviorBase :jm_isWaypointListEmptyOrOnlyTargets_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :SHORTER_THAN_CURRENT_TARGET_DISTANCE))
            (JR/invoke @l_stringBuffer :jm_appendboolean_1 @l_isShorterThanCurrentTargetDistance)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :CURRENT_TARGET_DESTROYED))
            (JR/invoke @l_stringBuffer :jm_appendboolean_1 @l_isCurrentTargetDestroyed)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :CURRENT_TARGET_NOT_AVAILABLE))
            (JR/invoke @l_stringBuffer :jm_appendboolean_1 (nil? (JR/invoke @l_waypointBehaviorBase :jm_getCurrentTargetLayerInterface_0)))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget this :PROCESS_POSSIBLE_TARGET))))))

    
(defn jm_processSetTarget_4 [this p_associatedAdvancedRTSGameLayer p_waypointBehaviorBase p_layerInterface p_anotherTargetDistance]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_waypointBehaviorBase (volatile! p_waypointBehaviorBase) l_layerInterface (volatile! p_layerInterface) l_anotherTargetDistance (volatile! p_anotherTargetDistance) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_waypointBehaviorBase :jm_getCurrentTargetingStateString_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :ENEMY_POSSIBLE_TARGET))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_layerInterface :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " anotherTargetDistance: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_anotherTargetDistance)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: processPossibleTarget2")))

    
(defn jm_processPossibleTargetCloser_4 [this p_associatedAdvancedRTSGameLayer p_waypointBehaviorBase p_layerInterface p_anotherTargetDistance]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_waypointBehaviorBase (volatile! p_waypointBehaviorBase) l_layerInterface (volatile! p_layerInterface) l_anotherTargetDistance (volatile! p_anotherTargetDistance) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_waypointBehaviorBase :jm_getCurrentTargetingStateString_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :ENEMY_POSSIBLE_TARGET))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_layerInterface :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " anotherTargetDistance: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_anotherTargetDistance)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: processPossibleTarget3")))

    
(defn jm_setTarget_4 [this p_associatedAdvancedRTSGameLayer p_waypointBehaviorBase p_layerInterface p_anotherTargetDistance]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_waypointBehaviorBase (volatile! p_waypointBehaviorBase) l_layerInterface (volatile! p_layerInterface) l_anotherTargetDistance (volatile! p_anotherTargetDistance) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_waypointBehaviorBase :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " targeting: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_layerInterface :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " at: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_anotherTargetDistance)
        (JR/invoke @l_stringBuffer :jm_append_1 " instead of: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_waypointBehaviorBase :jm_getCurrentTargetingStateString_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: setTarget")))

    
(defn jm_setTargetPath_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Target Destroyed" this "selected: setTargetPath")))

    
(defn jm_setTargetPathIgnoreNewPath_2 [this p_associatedAdvancedRTSGameLayer p_waypointBehaviorBase]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_waypointBehaviorBase (volatile! p_waypointBehaviorBase) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Set Path To Target: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke @l_waypointBehaviorBase :jm_getCurrentTargetLayerInterface_0) :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :stringUtil) :jm_toString_1 (JR/invoke @l_waypointBehaviorBase :jm_getCurrentTargetLayerInterface_0)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: setTargetPath")))

    
(defn jm_processWaypoint_4 [this p_associatedAdvancedRTSGameLayer p_waypointBehaviorBase p_targetLayer p_size]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_waypointBehaviorBase (volatile! p_waypointBehaviorBase) l_targetLayer (volatile! p_targetLayer) l_size (volatile! p_size) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Size: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_size)
        (JR/invoke @l_stringBuffer :jm_append_1 " Waypoint: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_targetLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Target: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :stringUtil) :jm_toString_1 (JR/invoke @l_waypointBehaviorBase :jm_getCurrentTargetLayerInterface_0)))
        (JR/invoke @l_stringBuffer :jm_append_1 " isTrackingWaypoint: ")
        (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke @l_waypointBehaviorBase :jm_isTrackingWaypoint_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " WaypointOverridesAttacking: ")
        (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke @l_waypointBehaviorBase :jm_isWaypointOverridesAttacking_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: processWaypoint")))

    
(defn jm_processWaypointTracked_2 [this p_associatedAdvancedRTSGameLayer p_waypointBehaviorBase]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_waypointBehaviorBase (volatile! p_waypointBehaviorBase) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " currentPathGeographicMapCellPosition: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :stringUtil) :jm_toString_1 (JR/invoke @l_waypointBehaviorBase :jm_getCurrentPathGeographicMapCellPosition_0)))
        (JR/invoke @l_stringBuffer :jm_append_1 " nextUnvisitedPathGeographicMapCellPosition: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :stringUtil) :jm_toString_1 (JR/invoke @l_waypointBehaviorBase :jm_getNextUnvisitedPathGeographicMapCellPosition_0)))
        (JR/invoke @l_stringBuffer :jm_append_1 " Tracked: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :stringUtil) :jm_toString_1 (JR/invoke (JR/invoke @l_waypointBehaviorBase :jm_getCurrentGeographicMapCellHistory_0) :jm_getTracked_0)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: processWaypoint")))

    
(defn jm_processWaypointTrackedVisit_2 [this p_associatedAdvancedRTSGameLayer p_geographicMapCellPosition]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Visited: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :stringUtil) :jm_toString_1 @l_geographicMapCellPosition))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: processWaypoint")))

    
(defn jm_processWaypointTrackedWithoutProgress_2 [this p_associatedAdvancedRTSGameLayer p_reason]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_reason (volatile! p_reason)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 @l_reason)) this "turnTo")))

    
(defn jm_wander_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0) this "wander")))

    
(defn jm_targetDestroyed_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " Target Destroyed")) this "selected: processTargeting")))

    
(defn jm_processTargeting_3 [this p_associatedAdvancedRTSGameLayer p_dx p_dy]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :positionStrings) :DX_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_dx)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :positionStrings) :DY_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_dy)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: processTargeting")))

    
(defn jm_processTargetingNonWayPoint_3 [this p_associatedAdvancedRTSGameLayer p_dx p_dy]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Targeting Non Waypoint ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :positionStrings) :DX_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_dx)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :positionStrings) :DY_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_dy)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: processTargeting")))

    
(defn jm_removeWaypoint_4 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_waypointLayer p_reason]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2) l_waypointLayer (volatile! p_waypointLayer) l_reason (volatile! p_reason) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_unitWaypointBehavior2 :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " remove: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_waypointLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " because: ")
        (JR/invoke @l_stringBuffer :jm_append_1 @l_reason)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: removeWaypoint")))

    
(defn jm_removeWaypointList_3 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_list]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2) l_list (volatile! p_list) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_unitWaypointBehavior2 :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Waypoints: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :stringUtil) :jm_toString_1 @l_list))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: removeWaypoint")))

    
(defn jm_removeWaypointClear_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " Clearing removed waypoint")) this "selected: removeWaypoint")))

    
(defn jm_clearTarget_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " Cleared Target")) this "selected: clearTarget")))

    
(defn jm_addWaypointFromUser_2 [this p_associatedAdvancedRTSGameLayer p_advancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_advancedRTSGameLayer (volatile! p_advancedRTSGameLayer) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Adding Waypoint to Selected: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_advancedRTSGameLayer :jm_getName_0))
        (if (some? (JR/invoke @l_advancedRTSGameLayer :jm_getParentLayer_0))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 " With Parent: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke @l_advancedRTSGameLayer :jm_getParentLayer_0) :jm_getName_0))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: onWaypointEvent")))

    
(defn jm_targetMovedSoRetarget_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " - target moved so retargeting")) this "turnTo")))



