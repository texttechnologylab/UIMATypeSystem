

/* First created by JCasGen Mon Feb 10 20:12:00 CET 2020 */
package org.texttechnologylab.annotation.isospace;

import org.apache.uima.jcas.JCas; 
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.TOP_Type;

import org.texttechnologylab.annotation.isospace.attributes.spacial_entity.EntityType;
import org.texttechnologylab.annotation.isospace.attributes.spacial_entity.Dimensionality;


/** 
 * Updated by JCasGen Thu Sep 03 10:00:15 CEST 2020
 * XML source: /home/staff_homes/abrami/Projects/UIMATypeSystem/src/main/resources/desc/type/TextTechnologyIsoSpace.xml
 * @generated */
public class SpatialEntity extends Entity {
  /** @generated
   * @ordered 
   */
  @SuppressWarnings ("hiding")
  public final static int typeIndexID = JCasRegistry.register(SpatialEntity.class);
  /** @generated
   * @ordered 
   */
  @SuppressWarnings ("hiding")
  public final static int type = typeIndexID;
  /** @generated
   * @return index of the type  
   */
  @Override
  public              int getTypeIndexID() {return typeIndexID;}
 
  /** Never called.  Disable default constructor
   * @generated */
  protected SpatialEntity() {/* intentionally empty block */}
    
  /** Internal - constructor used by generator 
   * @generated
   * @param addr low level Feature Structure reference
   * @param type the type of this Feature Structure 
   */
  public SpatialEntity(int addr, TOP_Type type) {
    super(addr, type);
    readObject();
  }
  
  /** @generated
   * @param jcas JCas to which this Feature Structure belongs 
   */
  public SpatialEntity(JCas jcas) {
    super(jcas);
    readObject();   
  } 

  /** @generated
   * @param jcas JCas to which this Feature Structure belongs
   * @param begin offset to the begin spot in the SofA
   * @param end offset to the end spot in the SofA 
  */  
  public SpatialEntity(JCas jcas, int begin, int end) {
    super(jcas);
    setBegin(begin);
    setEnd(end);
    readObject();
  }   

  /** 
   * <!-- begin-user-doc -->
   * Write your own initialization here
   * <!-- end-user-doc -->
   *
   * @generated modifiable 
   */
  private void readObject() {/*default - does nothing empty block */}
     
 
    
  //*--------------*
  //* Feature: entitiy_type

  /** getter for entitiy_type - gets Spatial Entitiy Type ( FAC | VEHICLE | PERSON | DYNAMIC_EVENT | ARTIFACT )
   * @generated
   * @return value of the feature 
   */
  public EntityType getEntitiy_type() {
    if (SpatialEntity_Type.featOkTst && ((SpatialEntity_Type)jcasType).casFeat_entitiy_type == null)
      jcasType.jcas.throwFeatMissing("entitiy_type", "org.texttechnologylab.annotation.isospace.SpatialEntity");
    return (EntityType)(jcasType.ll_cas.ll_getFSForRef(jcasType.ll_cas.ll_getRefValue(addr, ((SpatialEntity_Type)jcasType).casFeatCode_entitiy_type)));}
    
  /** setter for entitiy_type - sets Spatial Entitiy Type ( FAC | VEHICLE | PERSON | DYNAMIC_EVENT | ARTIFACT ) 
   * @generated
   * @param v value to set into the feature 
   */
  public void setEntitiy_type(EntityType v) {
    if (SpatialEntity_Type.featOkTst && ((SpatialEntity_Type)jcasType).casFeat_entitiy_type == null)
      jcasType.jcas.throwFeatMissing("entitiy_type", "org.texttechnologylab.annotation.isospace.SpatialEntity");
    jcasType.ll_cas.ll_setRefValue(addr, ((SpatialEntity_Type)jcasType).casFeatCode_entitiy_type, jcasType.ll_cas.ll_getFSRef(v));}    
   
    
  //*--------------*
  //* Feature: dimensionality

  /** getter for dimensionality - gets ( POINT | LINE | AREA | VOLUME )
   * @generated
   * @return value of the feature 
   */
  public Dimensionality getDimensionality() {
    if (SpatialEntity_Type.featOkTst && ((SpatialEntity_Type)jcasType).casFeat_dimensionality == null)
      jcasType.jcas.throwFeatMissing("dimensionality", "org.texttechnologylab.annotation.isospace.SpatialEntity");
    return (Dimensionality)(jcasType.ll_cas.ll_getFSForRef(jcasType.ll_cas.ll_getRefValue(addr, ((SpatialEntity_Type)jcasType).casFeatCode_dimensionality)));}
    
  /** setter for dimensionality - sets ( POINT | LINE | AREA | VOLUME ) 
   * @generated
   * @param v value to set into the feature 
   */
  public void setDimensionality(Dimensionality v) {
    if (SpatialEntity_Type.featOkTst && ((SpatialEntity_Type)jcasType).casFeat_dimensionality == null)
      jcasType.jcas.throwFeatMissing("dimensionality", "org.texttechnologylab.annotation.isospace.SpatialEntity");
    jcasType.ll_cas.ll_setRefValue(addr, ((SpatialEntity_Type)jcasType).casFeatCode_dimensionality, jcasType.ll_cas.ll_getFSRef(v));}    
  }

    