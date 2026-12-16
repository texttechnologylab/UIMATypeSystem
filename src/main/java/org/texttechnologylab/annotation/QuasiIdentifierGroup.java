

   
/* Apache UIMA v3 - First created by JCasGen Wed Dec 16 12:37:20 CET 2026 */

package org.texttechnologylab.annotation;
 

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.cas.impl.TypeSystemImpl;
import org.apache.uima.jcas.JCas; 
import org.apache.uima.jcas.JCasRegistry;


import org.apache.uima.jcas.cas.FSArray;
import de.tudarmstadt.ukp.dkpro.core.api.anomaly.type.Anomaly;
import org.apache.uima.jcas.tcas.Annotation;


/** Group of quasi-identifiers that together may re-identify one person
 * Updated by JCasGen Wed Dec 16 12:49:22 CET 2026
 * XML source: /home/staff_homes/aabusale/UIMATypeSystem/src/main/resources/desc/type/TextTechnologyAnonymization.xml
 * @generated */
public class QuasiIdentifierGroup extends Annotation {
 
  /** @generated
   * @ordered 
   */
  @SuppressWarnings ("hiding")
  public final static String _TypeName = "org.texttechnologylab.annotation.QuasiIdentifierGroup";
  
  /** @generated
   * @ordered 
   */
  @SuppressWarnings ("hiding")
  public final static int typeIndexID = JCasRegistry.register(QuasiIdentifierGroup.class);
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
 
 
  /* *******************
   *   Feature Offsets *
   * *******************/ 
   
  public final static String _FeatName_person = "person";
  public final static String _FeatName_level = "level";
  public final static String _FeatName_generalizations = "generalizations";
  public final static String _FeatName_members = "members";


  /* Feature Adjusted Offsets */
  private final static CallSite _FC_person = TypeSystemImpl.createCallSite(QuasiIdentifierGroup.class, "person");
  private final static MethodHandle _FH_person = _FC_person.dynamicInvoker();
  private final static CallSite _FC_level = TypeSystemImpl.createCallSite(QuasiIdentifierGroup.class, "level");
  private final static MethodHandle _FH_level = _FC_level.dynamicInvoker();
  private final static CallSite _FC_generalizations = TypeSystemImpl.createCallSite(QuasiIdentifierGroup.class, "generalizations");
  private final static MethodHandle _FH_generalizations = _FC_generalizations.dynamicInvoker();
  private final static CallSite _FC_members = TypeSystemImpl.createCallSite(QuasiIdentifierGroup.class, "members");
  private final static MethodHandle _FH_members = _FC_members.dynamicInvoker();

   
  /** Never called.  Disable default constructor
   * @generated */
  @Deprecated
  @SuppressWarnings ("deprecation")
  protected QuasiIdentifierGroup() {/* intentionally empty block */}
    
  /** Internal - constructor used by generator 
   * @generated
   * @param casImpl the CAS this Feature Structure belongs to
   * @param type the type of this Feature Structure 
   */
  public QuasiIdentifierGroup(TypeImpl type, CASImpl casImpl) {
    super(type, casImpl);
    readObject();
  }
  
  /** @generated
   * @param jcas JCas to which this Feature Structure belongs 
   */
  public QuasiIdentifierGroup(JCas jcas) {
    super(jcas);
    readObject();   
  } 


  /** @generated
   * @param jcas JCas to which this Feature Structure belongs
   * @param begin offset to the begin spot in the SofA
   * @param end offset to the end spot in the SofA 
  */  
  public QuasiIdentifierGroup(JCas jcas, int begin, int end) {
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
  //* Feature: person

  /** getter for person - gets Identifier of the person the group refers to
   * @generated
   * @return value of the feature 
   */
  public String getPerson() { 
    return _getStringValueNc(wrapGetIntCatchException(_FH_person));
  }
    
  /** setter for person - sets Identifier of the person the group refers to 
   * @generated
   * @param v value to set into the feature 
   */
  public void setPerson(String v) {
    _setStringValueNfc(wrapGetIntCatchException(_FH_person), v);
  }    
    
   
    
  //*--------------*
  //* Feature: level

  /** getter for level - gets Re-identification risk or anonymization level of the group
   * @generated
   * @return value of the feature 
   */
  public String getLevel() { 
    return _getStringValueNc(wrapGetIntCatchException(_FH_level));
  }
    
  /** setter for level - sets Re-identification risk or anonymization level of the group 
   * @generated
   * @param v value to set into the feature 
   */
  public void setLevel(String v) {
    _setStringValueNfc(wrapGetIntCatchException(_FH_level), v);
  }    
    
   
    
  //*--------------*
  //* Feature: generalizations

  /** getter for generalizations - gets Generalizations applied to the group members
   * @generated
   * @return value of the feature 
   */
  public String getGeneralizations() { 
    return _getStringValueNc(wrapGetIntCatchException(_FH_generalizations));
  }
    
  /** setter for generalizations - sets Generalizations applied to the group members 
   * @generated
   * @param v value to set into the feature 
   */
  public void setGeneralizations(String v) {
    _setStringValueNfc(wrapGetIntCatchException(_FH_generalizations), v);
  }    
    
   
    
  //*--------------*
  //* Feature: members

  /** getter for members - gets Anomaly annotations that make up this quasi-identifier group
   * @generated
   * @return value of the feature 
   */
  @SuppressWarnings("unchecked")
  public FSArray<Anomaly> getMembers() { 
    return (FSArray<Anomaly>)(_getFeatureValueNc(wrapGetIntCatchException(_FH_members)));
  }
    
  /** setter for members - sets Anomaly annotations that make up this quasi-identifier group 
   * @generated
   * @param v value to set into the feature 
   */
  public void setMembers(FSArray<Anomaly> v) {
    _setFeatureValueNcWj(wrapGetIntCatchException(_FH_members), v);
  }    
    
    
  /** indexed getter for members - gets an indexed value - Anomaly annotations that make up this quasi-identifier group
   * @generated
   * @param i index in the array to get
   * @return value of the element at index i 
   */
  @SuppressWarnings("unchecked")
  public Anomaly getMembers(int i) {
     return (Anomaly)(((FSArray<Anomaly>)(_getFeatureValueNc(wrapGetIntCatchException(_FH_members)))).get(i));
  } 

  /** indexed setter for members - sets an indexed value - Anomaly annotations that make up this quasi-identifier group
   * @generated
   * @param i index in the array to set
   * @param v value to set into the array 
   */
  @SuppressWarnings("unchecked")
    public void setMembers(int i, Anomaly v) {
    ((FSArray<Anomaly>)(_getFeatureValueNc(wrapGetIntCatchException(_FH_members)))).set(i, v);
  }  
  }

    