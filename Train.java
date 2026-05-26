package com.railway.model;

import java.math.BigDecimal;

public class Train {

    private int        trainId;
    private String     trainNumber;
    private String     trainName;
    private String     sourceStation;
    private String     destinationStation;
    private String     departureTime;
    private String     arrivalTime;
    private int        totalSleeper;
    private int        totalAC3;
    private int        totalAC2;
    private int        totalAC1;
    private BigDecimal fareSleeper;
    private BigDecimal fareAC3;
    private BigDecimal fareAC2;
    private BigDecimal fareAC1;

    private boolean    isActive;
    public Train() {}
    public Train(String trainNumber, String trainName,
                 String source, String destination,
                 String departure, String arrival) {
        this.trainNumber       = trainNumber;
        this.trainName         = trainName;
        this.sourceStation     = source;
        this.destinationStation= destination;
        this.departureTime     = departure;
        this.arrivalTime       = arrival;
        this.isActive          = true;
        this.totalSleeper = 100; this.totalAC3 = 60;
        this.totalAC2     = 40;  this.totalAC1 = 20;
        this.fareSleeper = BigDecimal.valueOf(300);
        this.fareAC3     = BigDecimal.valueOf(600);
        this.fareAC2     = BigDecimal.valueOf(900);
        this.fareAC1     = BigDecimal.valueOf(1500);
    }

    public int totalCapacity() {
        return totalSleeper + totalAC3 + totalAC2 + totalAC1;
    }

    public BigDecimal fareForClass(String classType) {
        return switch (classType.toUpperCase()) {
            case "AC1"    -> fareAC1;
            case "AC2"    -> fareAC2;
            case "AC3"    -> fareAC3;
            default       -> fareSleeper;
        };
    }

    public int capacityForClass(String classType) {
        return switch (classType.toUpperCase()) {
            case "AC1"    -> totalAC1;
            case "AC2"    -> totalAC2;
            case "AC3"    -> totalAC3;
            default       -> totalSleeper;
        };
    }

    public int        getTrainId()            { return trainId;           }
    public String     getTrainNumber()        { return trainNumber;       }
    public String     getTrainName()          { return trainName;         }
    public String     getSourceStation()      { return sourceStation;     }
    public String     getDestinationStation() { return destinationStation;}
    public String     getDepartureTime()      { return departureTime;     }
    public String     getArrivalTime()        { return arrivalTime;       }
    public int        getTotalSleeper()       { return totalSleeper;      }
    public int        getTotalAC3()           { return totalAC3;          }
    public int        getTotalAC2()           { return totalAC2;          }
    public int        getTotalAC1()           { return totalAC1;          }
    public BigDecimal getFareSleeper()        { return fareSleeper;       }
    public BigDecimal getFareAC3()            { return fareAC3;           }
    public BigDecimal getFareAC2()            { return fareAC2;           }
    public BigDecimal getFareAC1()            { return fareAC1;           }
    public boolean    isActive()              { return isActive;          }

    public void setTrainId(int id)                          { this.trainId           = id;    }
    public void setTrainNumber(String n)                    { this.trainNumber       = n;     }
    public void setTrainName(String n)                      { this.trainName         = n;     }
    public void setSourceStation(String s)                  { this.sourceStation     = s;     }
    public void setDestinationStation(String d)             { this.destinationStation= d;     }
    public void setDepartureTime(String t)                  { this.departureTime     = t;     }
    public void setArrivalTime(String t)                    { this.arrivalTime       = t;     }
    public void setTotalSleeper(int n)                      { this.totalSleeper      = n;     }
    public void setTotalAC3(int n)                          { this.totalAC3          = n;     }
    public void setTotalAC2(int n)                          { this.totalAC2          = n;     }
    public void setTotalAC1(int n)                          { this.totalAC1          = n;     }
    public void setFareSleeper(BigDecimal f)                { this.fareSleeper       = f;     }
    public void setFareAC3(BigDecimal f)                    { this.fareAC3           = f;     }
    public void setFareAC2(BigDecimal f)                    { this.fareAC2           = f;     }
    public void setFareAC1(BigDecimal f)                    { this.fareAC1           = f;     }
    public void setActive(boolean a)                        { this.isActive          = a;     }

    @Override
    public String toString() {
        return trainNumber + " - " + trainName;
    }
}