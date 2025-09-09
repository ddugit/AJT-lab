/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package builderpattern;
import java.util.*;
class travelPackage{
    String flightTickets;
    boolean hotelStay;
    boolean localTransport;
    String meals;
    String guidedTours;

    public travelPackage(Builder b) {
        this.flightTickets = b.flightTickets;
        this.hotelStay = b.hotelStay;
        this.localTransport = b.localTransport;
        this.meals = b.meals;
        this.guidedTours = b.guidedTours;
    }
   
    static class Builder{
         
        String flightTickets;
        boolean hotelStay;
        boolean localTransport;
        String meals;
        String guidedTours;

        public Builder setFlightTickets(String flightTickets) {
            this.flightTickets = flightTickets;
            return this;
        }

        public Builder setHotelStay(boolean hotelStay) {
            this.hotelStay = hotelStay;
              return this;
        }

        public Builder setLocalTransport(boolean localTransport) {
            this.localTransport = localTransport;
             return this;
        }

        public Builder setMeals(String meals) {
            this.meals = meals;
              return this;
        }

        public Builder setGuidedTours(String guidedTours) {
            this.guidedTours = guidedTours;
              return this;
        }
        
        public travelPackage build(){
            return new travelPackage(this);
        }
    }
     
    @Override
    public String toString() {
        return "travelPackage{" + "flightTickets=" + flightTickets + ", hotelStay=" + hotelStay + ", localTransport=" + localTransport + ", meals=" + meals + ", guidedTours=" + guidedTours + '}';
    }
    
   
}

public class BuilderPattern {

    
    public static void main(String[] args) {

        
        travelPackage t1  = new travelPackage.Builder().setFlightTickets("101").setLocalTransport(true).setMeals("rice").build();
        System.out.println(t1);
        
    }
    
}
