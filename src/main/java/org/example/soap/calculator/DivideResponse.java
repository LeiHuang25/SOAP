package org.example.soap.calculator;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
 "divideResult"
})
@XmlRootElement(name = "DivideResponse", namespace = "http://tempuri.org/")
public class DivideResponse {

 @XmlElement(name = "DivideResult", namespace = "http://tempuri.org/")
 protected int divideResult;

 public int getDivideResult() {
     return divideResult;
 }

 public void setDivideResult(int value) {
     this.divideResult = value;
 }
}