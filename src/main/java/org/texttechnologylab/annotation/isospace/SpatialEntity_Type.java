
/* First created by JCasGen Mon Feb 10 20:12:00 CET 2020 */
package org.texttechnologylab.annotation.isospace;

import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.cas.Type;
import org.apache.uima.cas.impl.FeatureImpl;
import org.apache.uima.cas.Feature;

/** 
 * Updated by JCasGen Thu Sep 03 10:00:15 CEST 2020
 * @generated */
public class SpatialEntity_Type extends Entity_Type {
  /** @generated */
  @SuppressWarnings ("hiding")
  public final static int typeIndexID = SpatialEntity.typeIndexID;
  /** @generated 
     @modifiable */
  @SuppressWarnings ("hiding")
  public final static boolean featOkTst = JCasRegistry.getFeatOkTst("org.texttechnologylab.annotation.isospace.SpatialEntity");
 
  /** @generated */
  final Feature casFeat_entitiy_type;
  /** @generated */
  final int     casFeatCode_entitiy_type;
  /** @generated
   * @param addr low level Feature Structure reference
   * @return the feature value 
   */ 
  public int getEntitiy_type(int addr) {
        if (featOkTst && casFeat_entitiy_type == null)
      jcas.throwFeatMissing("entitiy_type", "org.texttechnologylab.annotation.isospace.SpatialEntity");
    return ll_cas.ll_getRefValue(addr, casFeatCode_entitiy_type);
  }
  /** @generated
   * @param addr low level Feature Structure reference
   * @param v value to set 
   */    
  public void setEntitiy_type(int addr, int v) {
        if (featOkTst && casFeat_entitiy_type == null)
      jcas.throwFeatMissing("entitiy_type", "org.texttechnologylab.annotation.isospace.SpatialEntity");
    ll_cas.ll_setRefValue(addr, casFeatCode_entitiy_type, v);}
    
  
 
  /** @generated */
  final Feature casFeat_dimensionality;
  /** @generated */
  final int     casFeatCode_dimensionality;
  /** @generated
   * @param addr low level Feature Structure reference
   * @return the feature value 
   */ 
  public int getDimensionality(int addr) {
        if (featOkTst && casFeat_dimensionality == null)
      jcas.throwFeatMissing("dimensionality", "org.texttechnologylab.annotation.isospace.SpatialEntity");
    return ll_cas.ll_getRefValue(addr, casFeatCode_dimensionality);
  }
  /** @generated
   * @param addr low level Feature Structure reference
   * @param v value to set 
   */    
  public void setDimensionality(int addr, int v) {
        if (featOkTst && casFeat_dimensionality == null)
      jcas.throwFeatMissing("dimensionality", "org.texttechnologylab.annotation.isospace.SpatialEntity");
    ll_cas.ll_setRefValue(addr, casFeatCode_dimensionality, v);}
    
  



  /** initialize variables to correspond with Cas Type and Features
	 * @generated
	 * @param jcas JCas
	 * @param casType Type 
	 */
  public SpatialEntity_Type(JCas jcas, Type casType) {
    super(jcas, casType);
    casImpl.getFSClassRegistry().addGeneratorForType((TypeImpl)this.casType, getFSGenerator());

 
    casFeat_entitiy_type = jcas.getRequiredFeatureDE(casType, "entitiy_type", "org.texttechnologylab.annotation.isospace.attributes.spacial_entity.EntityType", featOkTst);
    casFeatCode_entitiy_type  = (null == casFeat_entitiy_type) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl)casFeat_entitiy_type).getCode();

 
    casFeat_dimensionality = jcas.getRequiredFeatureDE(casType, "dimensionality", "org.texttechnologylab.annotation.isospace.attributes.spacial_entity.Dimensionality", featOkTst);
    casFeatCode_dimensionality  = (null == casFeat_dimensionality) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl)casFeat_dimensionality).getCode();

  }
}



    