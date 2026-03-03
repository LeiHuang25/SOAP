package org.example.soap.calculator;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
 "multiplyResult"
})
@XmlRootElement(name = "MultiplyResponse", namespace = "http://tempuri.org/")
public class MultiplyResponse {

 @XmlElement(name = "MultiplyResult", namespace = "http://tempuri.org/")
 protected int multiplyResult;

 public int getMultiplyResult() {
     return multiplyResult;
 }

 public void setMultiplyResult(int value) {
     this.multiplyResult = value;
 }
}