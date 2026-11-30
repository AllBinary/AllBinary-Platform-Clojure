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
;; package org.allbinary.game.behavior.topview

(ns GeographicMapTopViewLayerBehavior)

(JR/register 'GeographicMapTopViewLayerBehavior 'TopViewGameLayerBehavior '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_maxGravityActionIndex]
  (let [ l_maxGravityActionIndex (volatile! p_maxGravityActionIndex)]
        (TopViewGameLayerBehavior/jinit_1 this @l_maxGravityActionIndex) (jinitfields this))
  this)

(defn jnew_1 [p_maxGravityActionIndex ]
  (let [o (JR/alloc 'GeographicMapTopViewLayerBehavior)] (jinit_1 o p_maxGravityActionIndex) o))

    
(defn jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMapLocation_6 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer p_x p_y]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer) l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))

    
(defn jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMap_5 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPosition p_velocityProperties p_layer]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer)]
        (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))

    
(defn jm_getGeographicMapCellPositionFromListIfNotSolidBlockOrOffMap_5 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPositionList p_velocityProperties p_layer]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_geographicMapCellPositionList (volatile! p_geographicMapCellPositionList) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer)]
        (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))

    
(defn jm_gravity_4 [this p_velocityProperties p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPosition]
  (let [ l_velocityProperties (volatile! p_velocityProperties) l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        nil))

    
(defn jm_left_4 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer)]
        nil))

    
(defn jm_move_6 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer p_x p_y]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer) l_x (volatile! p_x) l_y (volatile! p_y)]
        false))

    
(defn jm_moveAndLand_7 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPosition p_velocityProperties p_layer p_x p_y]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer) l_x (volatile! p_x) l_y (volatile! p_y)]
        nil))

    
(defn jm_right_4 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer)]
        nil))

    
(defn jm_hasSolidBlock_2 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_size (volatile! nil) l_basicTopViewGeographicMapCellTypeFactory (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_size (JR/alen @l_geographicMapInterfaceArray))
        (vreset! l_basicTopViewGeographicMapCellTypeFactory nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_basicTopViewGeographicMapCellTypeFactory (JR/invoke (JR/aget* @l_geographicMapInterfaceArray @l_index) :jm_getGeographicMapCellTypeFactory_0))
            (if (JR/invoke (JR/fget @l_basicTopViewGeographicMapCellTypeFactory :BLOCK_CELL_TYPE) :jm_isType_1 (JR/aget* @l_geographicMapCellTypeArray @l_index))
                (do
                (JR/jreturn true)))))
        false)))

    
(defn jm_isOffMap_2 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_size (volatile! nil) l_basicTopViewGeographicMapCellTypeFactory (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_size (JR/alen @l_geographicMapInterfaceArray))
        (vreset! l_basicTopViewGeographicMapCellTypeFactory nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_basicTopViewGeographicMapCellTypeFactory (JR/invoke (JR/aget* @l_geographicMapInterfaceArray @l_index) :jm_getGeographicMapCellTypeFactory_0))
            (if (JR/invoke (JR/fget @l_basicTopViewGeographicMapCellTypeFactory :OFF_MAP_CELL_TYPE) :jm_isType_1 (JR/aget* @l_geographicMapCellTypeArray @l_index))
                (do
                (JR/jreturn true)))))
        false)))



