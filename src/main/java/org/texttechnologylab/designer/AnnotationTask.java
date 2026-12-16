

/* First created by JCasGen Mon Feb 10 16:50:24 CET 2020 */
package org.texttechnologylab.designer;

import org.apache.uima.jcas.JCas; 
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.TOP_Type;

import org.apache.uima.jcas.tcas.Annotation;


/** 
 * Updated by JCasGen Mon Feb 10 18:25:29 CET 2020
 * XML source: /home/staff_homes/abrami/Projects/UIMATypeSystem/src/main/resources/desc/type/TextTechnologyAnnotationDesigner.xml
 * @generated */
public class AnnotationTask extends Annotation {
  /** @generated
   * @ordered 
   */
  @SuppressWarnings ("hiding")
  public final static int typeIndexID = JCasRegistry.register(AnnotationTask.class);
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
  protected AnnotationTask() {/* intentionally empty block */}
    
  /** Internal - constructor used by generator 
   * @generated
   * @param addr low level Feature Structure reference
   * @param type the type of this Feature Structure 
   */
  public AnnotationTask(int addr, TOP_Type type) {
    super(addr, type);
    readObject();
  }
  
  /** @generated
   * @param jcas JCas to which this Feature Structure belongs 
   */
  public AnnotationTask(JCas jcas) {
    super(jcas);
    readObject();   
  } 

  /** @generated
   * @param jcas JCas to which this Feature Structure belongs
   * @param begin offset to the begin spot in the SofA
   * @param end offset to the end spot in the SofA 
  */  
  public AnnotationTask(JCas jcas, int begin, int end) {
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
  //* Feature: classType

  /** getter for classType - gets 
   * @generated
   * @return value of the feature 
   */
  public AnnotationClass getClassType() {
    if (AnnotationTask_Type.featOkTst && ((AnnotationTask_Type)jcasType).casFeat_classType == null)
      jcasType.jcas.throwFeatMissing("classType", "org.texttechnologylab.designer.AnnotationTask");
    return (AnnotationClass)(jcasType.ll_cas.ll_getFSForRef(jcasType.ll_cas.ll_getRefValue(addr, ((AnnotationTask_Type)jcasType).casFeatCode_classType)));}
    
  /** setter for classType - sets  
   * @generated
   * @param v value to set into the feature 
   */
  public void setClassType(AnnotationClass v) {
    if (AnnotationTask_Type.featOkTst && ((AnnotationTask_Type)jcasType).casFeat_classType == null)
      jcasType.jcas.throwFeatMissing("classType", "org.texttechnologylab.designer.AnnotationTask");
    jcasType.ll_cas.ll_setRefValue(addr, ((AnnotationTask_Type)jcasType).casFeatCode_classType, jcasType.ll_cas.ll_getFSRef(v));}    
   
    
  //*--------------*
  //* Feature: name

  /** getter for name - gets 
   * @generated
   * @return value of the feature 
   */
  public String getName() {
    if (AnnotationTask_Type.featOkTst && ((AnnotationTask_Type)jcasType).casFeat_name == null)
      jcasType.jcas.throwFeatMissing("name", "org.texttechnologylab.designer.AnnotationTask");
    return jcasType.ll_cas.ll_getStringValue(addr, ((AnnotationTask_Type)jcasType).casFeatCode_name);}
    
  /** setter for name - sets  
   * @generated
   * @param v value to set into the feature 
   */
  public void setName(String v) {
    if (AnnotationTask_Type.featOkTst && ((AnnotationTask_Type)jcasType).casFeat_name == null)
      jcasType.jcas.throwFeatMissing("name", "org.texttechnologylab.designer.AnnotationTask");
    jcasType.ll_cas.ll_setStringValue(addr, ((AnnotationTask_Type)jcasType).casFeatCode_name, v);}    
   
    
  //*--------------*
  //* Feature: description

  /** getter for description - gets 
   * @generated
   * @return value of the feature 
   */
  public String getDescription() {
    if (AnnotationTask_Type.featOkTst && ((AnnotationTask_Type)jcasType).casFeat_description == null)
      jcasType.jcas.throwFeatMissing("description", "org.texttechnologylab.designer.AnnotationTask");
    return jcasType.ll_cas.ll_getStringValue(addr, ((AnnotationTask_Type)jcasType).casFeatCode_description);}
    
  /** setter for description - sets  
   * @generated
   * @param v value to set into the feature 
   */
  public void setDescription(String v) {
    if (AnnotationTask_Type.featOkTst && ((AnnotationTask_Type)jcasType).casFeat_description == null)
      jcasType.jcas.throwFeatMissing("description", "org.texttechnologylab.designer.AnnotationTask");
    jcasType.ll_cas.ll_setStringValue(addr, ((AnnotationTask_Type)jcasType).casFeatCode_description, v);}    
   
    
  //*--------------*
  //* Feature: parant

  /** getter for parant - gets 
   * @generated
   * @return value of the feature 
   */
  public AnnotationTask getParant() {
    if (AnnotationTask_Type.featOkTst && ((AnnotationTask_Type)jcasType).casFeat_parant == null)
      jcasType.jcas.throwFeatMissing("parant", "org.texttechnologylab.designer.AnnotationTask");
    return (AnnotationTask)(jcasType.ll_cas.ll_getFSForRef(jcasType.ll_cas.ll_getRefValue(addr, ((AnnotationTask_Type)jcasType).casFeatCode_parant)));}
    
  /** setter for parant - sets  
   * @generated
   * @param v value to set into the feature 
   */
  public void setParant(AnnotationTask v) {
    if (AnnotationTask_Type.featOkTst && ((AnnotationTask_Type)jcasType).casFeat_parant == null)
      jcasType.jcas.throwFeatMissing("parant", "org.texttechnologylab.designer.AnnotationTask");
    jcasType.ll_cas.ll_setRefValue(addr, ((AnnotationTask_Type)jcasType).casFeatCode_parant, jcasType.ll_cas.ll_getFSRef(v));}    
  }

    