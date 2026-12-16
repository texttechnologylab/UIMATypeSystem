

/* First created by JCasGen Mon Feb 10 16:50:24 CET 2020 */
package org.texttechnologylab.designer;

import org.apache.uima.jcas.JCas; 
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.TOP_Type;

import org.apache.uima.jcas.cas.TOP;
import org.apache.uima.jcas.cas.AnnotationBase;


/** 
 * Updated by JCasGen Mon Feb 10 18:25:29 CET 2020
 * XML source: /home/staff_homes/abrami/Projects/UIMATypeSystem/src/main/resources/desc/type/TextTechnologyAnnotationDesigner.xml
 * @generated */
public class AnnotationTupleDescription extends AnnotationBase {
  /** @generated
   * @ordered 
   */
  @SuppressWarnings ("hiding")
  public final static int typeIndexID = JCasRegistry.register(AnnotationTupleDescription.class);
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
  protected AnnotationTupleDescription() {/* intentionally empty block */}
    
  /** Internal - constructor used by generator 
   * @generated
   * @param addr low level Feature Structure reference
   * @param type the type of this Feature Structure 
   */
  public AnnotationTupleDescription(int addr, TOP_Type type) {
    super(addr, type);
    readObject();
  }
  
  /** @generated
   * @param jcas JCas to which this Feature Structure belongs 
   */
  public AnnotationTupleDescription(JCas jcas) {
    super(jcas);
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
  //* Feature: key

  /** getter for key - gets 
   * @generated
   * @return value of the feature 
   */
  public String getKey() {
    if (AnnotationTupleDescription_Type.featOkTst && ((AnnotationTupleDescription_Type)jcasType).casFeat_key == null)
      jcasType.jcas.throwFeatMissing("key", "org.texttechnologylab.designer.AnnotationTupleDescription");
    return jcasType.ll_cas.ll_getStringValue(addr, ((AnnotationTupleDescription_Type)jcasType).casFeatCode_key);}
    
  /** setter for key - sets  
   * @generated
   * @param v value to set into the feature 
   */
  public void setKey(String v) {
    if (AnnotationTupleDescription_Type.featOkTst && ((AnnotationTupleDescription_Type)jcasType).casFeat_key == null)
      jcasType.jcas.throwFeatMissing("key", "org.texttechnologylab.designer.AnnotationTupleDescription");
    jcasType.ll_cas.ll_setStringValue(addr, ((AnnotationTupleDescription_Type)jcasType).casFeatCode_key, v);}    
   
    
  //*--------------*
  //* Feature: TOPtype

  /** getter for TOPtype - gets 
   * @generated
   * @return value of the feature 
   */
  public TOP getTOPtype() {
    if (AnnotationTupleDescription_Type.featOkTst && ((AnnotationTupleDescription_Type)jcasType).casFeat_TOPtype == null)
      jcasType.jcas.throwFeatMissing("TOPtype", "org.texttechnologylab.designer.AnnotationTupleDescription");
    return (TOP)(jcasType.ll_cas.ll_getFSForRef(jcasType.ll_cas.ll_getRefValue(addr, ((AnnotationTupleDescription_Type)jcasType).casFeatCode_TOPtype)));}
    
  /** setter for TOPtype - sets  
   * @generated
   * @param v value to set into the feature 
   */
  public void setTOPtype(TOP v) {
    if (AnnotationTupleDescription_Type.featOkTst && ((AnnotationTupleDescription_Type)jcasType).casFeat_TOPtype == null)
      jcasType.jcas.throwFeatMissing("TOPtype", "org.texttechnologylab.designer.AnnotationTupleDescription");
    jcasType.ll_cas.ll_setRefValue(addr, ((AnnotationTupleDescription_Type)jcasType).casFeatCode_TOPtype, jcasType.ll_cas.ll_getFSRef(v));}    
  }

    