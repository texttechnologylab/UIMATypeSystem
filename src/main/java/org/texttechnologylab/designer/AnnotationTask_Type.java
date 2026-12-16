
/* First created by JCasGen Mon Feb 10 16:50:24 CET 2020 */
package org.texttechnologylab.designer;

import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.cas.Type;
import org.apache.uima.cas.impl.FeatureImpl;
import org.apache.uima.cas.Feature;
import org.apache.uima.jcas.tcas.Annotation_Type;

/** 
 * Updated by JCasGen Mon Feb 10 18:25:29 CET 2020
 * @generated */
public class AnnotationTask_Type extends Annotation_Type {
  /** @generated */
  @SuppressWarnings ("hiding")
  public final static int typeIndexID = AnnotationTask.typeIndexID;
  /** @generated 
     @modifiable */
  @SuppressWarnings ("hiding")
  public final static boolean featOkTst = JCasRegistry.getFeatOkTst("org.texttechnologylab.designer.AnnotationTask");
 
  /** @generated */
  final Feature casFeat_classType;
  /** @generated */
  final int     casFeatCode_classType;
  /** @generated
   * @param addr low level Feature Structure reference
   * @return the feature value 
   */ 
  public int getClassType(int addr) {
        if (featOkTst && casFeat_classType == null)
      jcas.throwFeatMissing("classType", "org.texttechnologylab.designer.AnnotationTask");
    return ll_cas.ll_getRefValue(addr, casFeatCode_classType);
  }
  /** @generated
   * @param addr low level Feature Structure reference
   * @param v value to set 
   */    
  public void setClassType(int addr, int v) {
        if (featOkTst && casFeat_classType == null)
      jcas.throwFeatMissing("classType", "org.texttechnologylab.designer.AnnotationTask");
    ll_cas.ll_setRefValue(addr, casFeatCode_classType, v);}
    
  
 
  /** @generated */
  final Feature casFeat_name;
  /** @generated */
  final int     casFeatCode_name;
  /** @generated
   * @param addr low level Feature Structure reference
   * @return the feature value 
   */ 
  public String getName(int addr) {
        if (featOkTst && casFeat_name == null)
      jcas.throwFeatMissing("name", "org.texttechnologylab.designer.AnnotationTask");
    return ll_cas.ll_getStringValue(addr, casFeatCode_name);
  }
  /** @generated
   * @param addr low level Feature Structure reference
   * @param v value to set 
   */    
  public void setName(int addr, String v) {
        if (featOkTst && casFeat_name == null)
      jcas.throwFeatMissing("name", "org.texttechnologylab.designer.AnnotationTask");
    ll_cas.ll_setStringValue(addr, casFeatCode_name, v);}
    
  
 
  /** @generated */
  final Feature casFeat_description;
  /** @generated */
  final int     casFeatCode_description;
  /** @generated
   * @param addr low level Feature Structure reference
   * @return the feature value 
   */ 
  public String getDescription(int addr) {
        if (featOkTst && casFeat_description == null)
      jcas.throwFeatMissing("description", "org.texttechnologylab.designer.AnnotationTask");
    return ll_cas.ll_getStringValue(addr, casFeatCode_description);
  }
  /** @generated
   * @param addr low level Feature Structure reference
   * @param v value to set 
   */    
  public void setDescription(int addr, String v) {
        if (featOkTst && casFeat_description == null)
      jcas.throwFeatMissing("description", "org.texttechnologylab.designer.AnnotationTask");
    ll_cas.ll_setStringValue(addr, casFeatCode_description, v);}
    
  
 
  /** @generated */
  final Feature casFeat_parant;
  /** @generated */
  final int     casFeatCode_parant;
  /** @generated
   * @param addr low level Feature Structure reference
   * @return the feature value 
   */ 
  public int getParant(int addr) {
        if (featOkTst && casFeat_parant == null)
      jcas.throwFeatMissing("parant", "org.texttechnologylab.designer.AnnotationTask");
    return ll_cas.ll_getRefValue(addr, casFeatCode_parant);
  }
  /** @generated
   * @param addr low level Feature Structure reference
   * @param v value to set 
   */    
  public void setParant(int addr, int v) {
        if (featOkTst && casFeat_parant == null)
      jcas.throwFeatMissing("parant", "org.texttechnologylab.designer.AnnotationTask");
    ll_cas.ll_setRefValue(addr, casFeatCode_parant, v);}
    
  



  /** initialize variables to correspond with Cas Type and Features
	 * @generated
	 * @param jcas JCas
	 * @param casType Type 
	 */
  public AnnotationTask_Type(JCas jcas, Type casType) {
    super(jcas, casType);
    casImpl.getFSClassRegistry().addGeneratorForType((TypeImpl)this.casType, getFSGenerator());

 
    casFeat_classType = jcas.getRequiredFeatureDE(casType, "classType", "org.texttechnologylab.designer.AnnotationClass", featOkTst);
    casFeatCode_classType  = (null == casFeat_classType) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl)casFeat_classType).getCode();

 
    casFeat_name = jcas.getRequiredFeatureDE(casType, "name", "uima.cas.String", featOkTst);
    casFeatCode_name  = (null == casFeat_name) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl)casFeat_name).getCode();

 
    casFeat_description = jcas.getRequiredFeatureDE(casType, "description", "uima.cas.String", featOkTst);
    casFeatCode_description  = (null == casFeat_description) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl)casFeat_description).getCode();

 
    casFeat_parant = jcas.getRequiredFeatureDE(casType, "parant", "org.texttechnologylab.designer.AnnotationTask", featOkTst);
    casFeatCode_parant  = (null == casFeat_parant) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl)casFeat_parant).getCode();

  }
}



    