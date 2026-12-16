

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
public class AnnotationTuple extends AnnotationBase {
  /** @generated
   * @ordered 
   */
  @SuppressWarnings ("hiding")
  public final static int typeIndexID = JCasRegistry.register(AnnotationTuple.class);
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
  protected AnnotationTuple() {/* intentionally empty block */}
    
  /** Internal - constructor used by generator 
   * @generated
   * @param addr low level Feature Structure reference
   * @param type the type of this Feature Structure 
   */
  public AnnotationTuple(int addr, TOP_Type type) {
    super(addr, type);
    readObject();
  }
  
  /** @generated
   * @param jcas JCas to which this Feature Structure belongs 
   */
  public AnnotationTuple(JCas jcas) {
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
  //* Feature: description

  /** getter for description - gets 
   * @generated
   * @return value of the feature 
   */
  public AnnotationTupleDescription getDescription() {
    if (AnnotationTuple_Type.featOkTst && ((AnnotationTuple_Type)jcasType).casFeat_description == null)
      jcasType.jcas.throwFeatMissing("description", "org.texttechnologylab.designer.AnnotationTuple");
    return (AnnotationTupleDescription)(jcasType.ll_cas.ll_getFSForRef(jcasType.ll_cas.ll_getRefValue(addr, ((AnnotationTuple_Type)jcasType).casFeatCode_description)));}
    
  /** setter for description - sets  
   * @generated
   * @param v value to set into the feature 
   */
  public void setDescription(AnnotationTupleDescription v) {
    if (AnnotationTuple_Type.featOkTst && ((AnnotationTuple_Type)jcasType).casFeat_description == null)
      jcasType.jcas.throwFeatMissing("description", "org.texttechnologylab.designer.AnnotationTuple");
    jcasType.ll_cas.ll_setRefValue(addr, ((AnnotationTuple_Type)jcasType).casFeatCode_description, jcasType.ll_cas.ll_getFSRef(v));}    
   
    
  //*--------------*
  //* Feature: value

  /** getter for value - gets 
   * @generated
   * @return value of the feature 
   */
  public TOP getValue() {
    if (AnnotationTuple_Type.featOkTst && ((AnnotationTuple_Type)jcasType).casFeat_value == null)
      jcasType.jcas.throwFeatMissing("value", "org.texttechnologylab.designer.AnnotationTuple");
    return (TOP)(jcasType.ll_cas.ll_getFSForRef(jcasType.ll_cas.ll_getRefValue(addr, ((AnnotationTuple_Type)jcasType).casFeatCode_value)));}
    
  /** setter for value - sets  
   * @generated
   * @param v value to set into the feature 
   */
  public void setValue(TOP v) {
    if (AnnotationTuple_Type.featOkTst && ((AnnotationTuple_Type)jcasType).casFeat_value == null)
      jcasType.jcas.throwFeatMissing("value", "org.texttechnologylab.designer.AnnotationTuple");
    jcasType.ll_cas.ll_setRefValue(addr, ((AnnotationTuple_Type)jcasType).casFeatCode_value, jcasType.ll_cas.ll_getFSRef(v));}    
  }

    