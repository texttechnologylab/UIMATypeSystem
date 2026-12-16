

/* First created by JCasGen Mon Feb 10 16:50:24 CET 2020 */
package org.texttechnologylab.designer;

import org.apache.uima.jcas.JCas; 
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.TOP_Type;

import org.apache.uima.jcas.cas.FSArray;
import org.apache.uima.jcas.cas.AnnotationBase;


/** 
 * Updated by JCasGen Mon Feb 10 18:25:29 CET 2020
 * XML source: /home/staff_homes/abrami/Projects/UIMATypeSystem/src/main/resources/desc/type/TextTechnologyAnnotationDesigner.xml
 * @generated */
public class AnnotationTaskDescription extends AnnotationBase {
  /** @generated
   * @ordered 
   */
  @SuppressWarnings ("hiding")
  public final static int typeIndexID = JCasRegistry.register(AnnotationTaskDescription.class);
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
  protected AnnotationTaskDescription() {/* intentionally empty block */}
    
  /** Internal - constructor used by generator 
   * @generated
   * @param addr low level Feature Structure reference
   * @param type the type of this Feature Structure 
   */
  public AnnotationTaskDescription(int addr, TOP_Type type) {
    super(addr, type);
    readObject();
  }
  
  /** @generated
   * @param jcas JCas to which this Feature Structure belongs 
   */
  public AnnotationTaskDescription(JCas jcas) {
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
  //* Feature: name

  /** getter for name - gets 
   * @generated
   * @return value of the feature 
   */
  public String getName() {
    if (AnnotationTaskDescription_Type.featOkTst && ((AnnotationTaskDescription_Type)jcasType).casFeat_name == null)
      jcasType.jcas.throwFeatMissing("name", "org.texttechnologylab.designer.AnnotationTaskDescription");
    return jcasType.ll_cas.ll_getStringValue(addr, ((AnnotationTaskDescription_Type)jcasType).casFeatCode_name);}
    
  /** setter for name - sets  
   * @generated
   * @param v value to set into the feature 
   */
  public void setName(String v) {
    if (AnnotationTaskDescription_Type.featOkTst && ((AnnotationTaskDescription_Type)jcasType).casFeat_name == null)
      jcasType.jcas.throwFeatMissing("name", "org.texttechnologylab.designer.AnnotationTaskDescription");
    jcasType.ll_cas.ll_setStringValue(addr, ((AnnotationTaskDescription_Type)jcasType).casFeatCode_name, v);}    
   
    
  //*--------------*
  //* Feature: items

  /** getter for items - gets 
   * @generated
   * @return value of the feature 
   */
  public FSArray getItems() {
    if (AnnotationTaskDescription_Type.featOkTst && ((AnnotationTaskDescription_Type)jcasType).casFeat_items == null)
      jcasType.jcas.throwFeatMissing("items", "org.texttechnologylab.designer.AnnotationTaskDescription");
    return (FSArray)(jcasType.ll_cas.ll_getFSForRef(jcasType.ll_cas.ll_getRefValue(addr, ((AnnotationTaskDescription_Type)jcasType).casFeatCode_items)));}
    
  /** setter for items - sets  
   * @generated
   * @param v value to set into the feature 
   */
  public void setItems(FSArray v) {
    if (AnnotationTaskDescription_Type.featOkTst && ((AnnotationTaskDescription_Type)jcasType).casFeat_items == null)
      jcasType.jcas.throwFeatMissing("items", "org.texttechnologylab.designer.AnnotationTaskDescription");
    jcasType.ll_cas.ll_setRefValue(addr, ((AnnotationTaskDescription_Type)jcasType).casFeatCode_items, jcasType.ll_cas.ll_getFSRef(v));}    
    
  /** indexed getter for items - gets an indexed value - 
   * @generated
   * @param i index in the array to get
   * @return value of the element at index i 
   */
  public AnnotationTask getItems(int i) {
    if (AnnotationTaskDescription_Type.featOkTst && ((AnnotationTaskDescription_Type)jcasType).casFeat_items == null)
      jcasType.jcas.throwFeatMissing("items", "org.texttechnologylab.designer.AnnotationTaskDescription");
    jcasType.jcas.checkArrayBounds(jcasType.ll_cas.ll_getRefValue(addr, ((AnnotationTaskDescription_Type)jcasType).casFeatCode_items), i);
    return (AnnotationTask)(jcasType.ll_cas.ll_getFSForRef(jcasType.ll_cas.ll_getRefArrayValue(jcasType.ll_cas.ll_getRefValue(addr, ((AnnotationTaskDescription_Type)jcasType).casFeatCode_items), i)));}

  /** indexed setter for items - sets an indexed value - 
   * @generated
   * @param i index in the array to set
   * @param v value to set into the array 
   */
  public void setItems(int i, AnnotationTask v) { 
    if (AnnotationTaskDescription_Type.featOkTst && ((AnnotationTaskDescription_Type)jcasType).casFeat_items == null)
      jcasType.jcas.throwFeatMissing("items", "org.texttechnologylab.designer.AnnotationTaskDescription");
    jcasType.jcas.checkArrayBounds(jcasType.ll_cas.ll_getRefValue(addr, ((AnnotationTaskDescription_Type)jcasType).casFeatCode_items), i);
    jcasType.ll_cas.ll_setRefArrayValue(jcasType.ll_cas.ll_getRefValue(addr, ((AnnotationTaskDescription_Type)jcasType).casFeatCode_items), i, jcasType.ll_cas.ll_getFSRef(v));}
  }

    