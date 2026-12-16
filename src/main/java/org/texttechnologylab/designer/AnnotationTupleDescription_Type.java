
/* First created by JCasGen Mon Feb 10 16:50:24 CET 2020 */
package org.texttechnologylab.designer;

import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.cas.Type;
import org.apache.uima.cas.impl.FeatureImpl;
import org.apache.uima.cas.Feature;
import org.apache.uima.jcas.cas.AnnotationBase_Type;

/** 
 * Updated by JCasGen Mon Feb 10 18:25:29 CET 2020
 * @generated */
public class AnnotationTupleDescription_Type extends AnnotationBase_Type {
  /** @generated */
  @SuppressWarnings ("hiding")
  public final static int typeIndexID = AnnotationTupleDescription.typeIndexID;
  /** @generated 
     @modifiable */
  @SuppressWarnings ("hiding")
  public final static boolean featOkTst = JCasRegistry.getFeatOkTst("org.texttechnologylab.designer.AnnotationTupleDescription");
 
  /** @generated */
  final Feature casFeat_key;
  /** @generated */
  final int     casFeatCode_key;
  /** @generated
   * @param addr low level Feature Structure reference
   * @return the feature value 
   */ 
  public String getKey(int addr) {
        if (featOkTst && casFeat_key == null)
      jcas.throwFeatMissing("key", "org.texttechnologylab.designer.AnnotationTupleDescription");
    return ll_cas.ll_getStringValue(addr, casFeatCode_key);
  }
  /** @generated
   * @param addr low level Feature Structure reference
   * @param v value to set 
   */    
  public void setKey(int addr, String v) {
        if (featOkTst && casFeat_key == null)
      jcas.throwFeatMissing("key", "org.texttechnologylab.designer.AnnotationTupleDescription");
    ll_cas.ll_setStringValue(addr, casFeatCode_key, v);}
    
  
 
  /** @generated */
  final Feature casFeat_TOPtype;
  /** @generated */
  final int     casFeatCode_TOPtype;
  /** @generated
   * @param addr low level Feature Structure reference
   * @return the feature value 
   */ 
  public int getTOPtype(int addr) {
        if (featOkTst && casFeat_TOPtype == null)
      jcas.throwFeatMissing("TOPtype", "org.texttechnologylab.designer.AnnotationTupleDescription");
    return ll_cas.ll_getRefValue(addr, casFeatCode_TOPtype);
  }
  /** @generated
   * @param addr low level Feature Structure reference
   * @param v value to set 
   */    
  public void setTOPtype(int addr, int v) {
        if (featOkTst && casFeat_TOPtype == null)
      jcas.throwFeatMissing("TOPtype", "org.texttechnologylab.designer.AnnotationTupleDescription");
    ll_cas.ll_setRefValue(addr, casFeatCode_TOPtype, v);}
    
  



  /** initialize variables to correspond with Cas Type and Features
	 * @generated
	 * @param jcas JCas
	 * @param casType Type 
	 */
  public AnnotationTupleDescription_Type(JCas jcas, Type casType) {
    super(jcas, casType);
    casImpl.getFSClassRegistry().addGeneratorForType((TypeImpl)this.casType, getFSGenerator());

 
    casFeat_key = jcas.getRequiredFeatureDE(casType, "key", "uima.cas.String", featOkTst);
    casFeatCode_key  = (null == casFeat_key) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl)casFeat_key).getCode();

 
    casFeat_TOPtype = jcas.getRequiredFeatureDE(casType, "TOPtype", "uima.cas.TOP", featOkTst);
    casFeatCode_TOPtype  = (null == casFeat_TOPtype) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl)casFeat_TOPtype).getCode();

  }
}



    