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
;; package org.allbinary.game.layer

(ns RTSLayer2LogHelper)

(JR/register 'RTSLayer2LogHelper nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (RTSLayer2LogHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'RTSLayer2LogHelper)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (RTSLayer2LogHelper/jstatic_instance)))

    
(defn jm_steeringUp_1 [this p_pathFindingLayerInterface]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface)]
        nil))

    
(defn jm_steeringFireOrStop_1 [this p_pathFindingLayerInterface]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface)]
        nil))

    
(defn jm_buildingAbove_1 [this p_pathFindingLayerInterface]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface)]
        nil))

    
(defn jm_buildingChaseLeft_2 [this p_pathFindingLayerInterface p_angle]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface) l_angle (volatile! p_angle)]
        nil))

    
(defn jm_buildingChaseRight_2 [this p_pathFindingLayerInterface p_angle]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface) l_angle (volatile! p_angle)]
        nil))

    
(defn jm_buildingDown_1 [this p_pathFindingLayerInterface]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface)]
        nil))

    
(defn jm_buildingChaseDown_2 [this p_pathFindingLayerInterface p_angle]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface) l_angle (volatile! p_angle)]
        nil))

    
(defn jm_buildingChaseUp_2 [this p_pathFindingLayerInterface p_angle]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface) l_angle (volatile! p_angle)]
        nil))

    
(defn jm_buildingLeft_0 [this]
  (let []
        nil))

    
(defn jm_buildingRight_0 [this]
  (let []
        nil))



