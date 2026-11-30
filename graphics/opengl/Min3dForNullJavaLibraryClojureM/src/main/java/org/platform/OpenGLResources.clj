;; Generated Code Do Not Modify
;; package org.platform

(ns OpenGLResources)

(JR/register 'OpenGLResources nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (OpenGLResources/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLResources)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (OpenGLResources/jstatic_instance)))

    
(defn jm_init_0 [this]
  (let []
        nil))

    
(defn jm_isExcluded_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/jthrow (new java.lang.RuntimeException))))

    
(defn jm_getIdentifier_3 [this p_name p_defType p_defPackage]
  (let [ l_name (volatile! p_name) l_defType (volatile! p_defType) l_defPackage (volatile! p_defPackage)]
        (JR/jthrow (new java.lang.RuntimeException))))

    
(defn jm_openRawResource_1 [this p_id]
  (let [ l_id (volatile! p_id)]
        (JR/jthrow (new java.lang.RuntimeException))))

    
(defn jm_openRawResourceFromName_1 [this p_resourceName]
  (let [ l_resourceName (volatile! p_resourceName)]
        (JR/jthrow (new java.lang.RuntimeException))))

    
(defn jm_getResourceAsStream_1 [this p_resourceName]
  (let [ l_resourceName (volatile! p_resourceName)]
        (JR/jthrow (new java.lang.RuntimeException))))

    
(defn jm_getPackageName_0 [this]
  (let []
        (JR/jthrow (new java.lang.RuntimeException))))



