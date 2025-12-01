package com.goutamprasad.bookmyshowllld.services;

import com.goutamprasad.bookmyshowllld.models.Show;
import com.goutamprasad.bookmyshowllld.models.ShowSeat;
import com.goutamprasad.bookmyshowllld.models.ShowSeatType;
import com.goutamprasad.bookmyshowllld.repositories.ShowSeatTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingAmountCalculator {
    private final ShowSeatTypeRepository showSeatTypeRepository;

    public BookingAmountCalculator(ShowSeatTypeRepository showSeatTypeRepository) {
        this.showSeatTypeRepository = showSeatTypeRepository;
    }

    public double calculateBookingAmount(Show show, List<ShowSeat> showSeats) {
        double amount = 0.0;

        List<ShowSeatType> showSeatTypes = showSeatTypeRepository.findAllByShow(show);

        for (ShowSeat showSeat: showSeats) { // 10
            for (ShowSeatType showSeatType: showSeatTypes) { // 3
                if(showSeat.getSeat().getSeatType() == showSeatType.getSeatType()) {
                    amount += showSeatType.getPrice();
                    break;
                }
            }
        }

        return amount;
    }
}
