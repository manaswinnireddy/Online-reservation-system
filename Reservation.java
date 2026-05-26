package com.railway.model;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

public class Reservation {

    private int        reservationId;
    private String     pnrNumber;
    private String     bookingId;
    private int        userId;
    private String     passengerName;
    private int        age;
    private String     gender;
    private String     trainNumber;
    private String     trainName;
    private String     classType;
    private Date       journeyDate;
    private String     sourceStation;
    private String     destinationStation;
    private String     seatNumber;
    private BigDecimal fare;
    private String     bookingStatus;   // CONFIRMED | WAITING | CANCELLED
    private String     paymentStatus;   // PAID | PENDING | REFUNDED
    private Timestamp  bookedAt;
    private String     username;

    public Reservation() {}

    public int        getReservationId()       { return reservationId;      }
    public String     getBookingId()           { return bookingId;          }
    public void       setBookingId(String bookingId) {this.bookingId = bookingId;}
    public String     getPnrNumber()           { return pnrNumber;          }
    public int        getUserId()              { return userId;             }
    public String     getPassengerName()       { return passengerName;      }
    public int        getAge()                 { return age;                }
    public String     getGender()              { return gender;             }
    public String     getTrainNumber()         { return trainNumber;        }
    public String     getTrainName()           { return trainName;          }
    public String     getClassType()           { return classType;          }
    public Date       getJourneyDate()         { return journeyDate;        }
    public String     getSourceStation()       { return sourceStation;      }
    public String     getDestinationStation()  { return destinationStation; }
    public String     getSeatNumber()          { return seatNumber;         }
    public BigDecimal getFare()                { return fare;               }
    public String     getBookingStatus()       { return bookingStatus;      }
    public String     getPaymentStatus()       { return paymentStatus;      }
    public Timestamp  getBookedAt()            { return bookedAt;           }
    public String     getUsername()            { return username;           }

    public void setUsername(String username)          {this.username = username;          }
    public void setReservationId(int id)              { this.reservationId      = id;     }
    public void setPnrNumber(String pnr)              { this.pnrNumber          = pnr;    }
    public void setUserId(int uid)                    { this.userId             = uid;    }
    public void setPassengerName(String name)         { this.passengerName      = name;   }
    public void setAge(int age)                       { this.age                = age;    }
    public void setGender(String gender)              { this.gender             = gender; }
    public void setTrainNumber(String tn)             { this.trainNumber        = tn;     }
    public void setTrainName(String tn)               { this.trainName          = tn;     }
    public void setJourneyDate(Date journeyDate)      { this.journeyDate = journeyDate;   }
    public void setClassType(String classType)        { this.classType = classType;       }
    public void setSourceStation(String s)            { this.sourceStation      = s;      }
    public void setDestinationStation(String d)       { this.destinationStation = d;      }
    public void setSeatNumber(String seatNumber)      { this.seatNumber = seatNumber;     }
    public void setFare(BigDecimal fare)              { this.fare               = fare;   }
    public void setBookingStatus(String status)       { this.bookingStatus      = status; }
    public void setPaymentStatus(String status)       { this.paymentStatus      = status; }
    public void setBookedAt(Timestamp ts)             { this.bookedAt           = ts;     }

    public boolean isConfirmed() { return "CONFIRMED".equalsIgnoreCase(bookingStatus); }
}