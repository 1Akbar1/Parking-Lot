import controller.ParkingController;
import model.*;
import model.constants.VehicleType;
import repository.*;
import service.InitialisationService;
import service.ParkingLotService;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GateRepository gateRepository = new GateRepositoryImpl();
        ParkingFloorRepository parkingFloorRepository = new ParkingFloorRepositoryImpl();
        ParkingLotRepository parkingLotRepository = new ParkingLotRepositoryImpl();
        ParkingSpotRepository parkingSpotRepository = new ParkingSpotRepositoryImpl();
        InitialisationService initialisationService = new InitialisationService
                (gateRepository, parkingFloorRepository,parkingLotRepository,parkingSpotRepository);
        ParkingLot lot = initialisationService.init();
        Vehicle vehicle = new Vehicle();
        System.out.println("Enter Vehicle number");
        String number = sc.nextLine();
        vehicle.setVehicleNumber(number);
        System.out.println("Enter Vehicle Type. Press 1 for TWO WHEELER and 2 for FOUR WHEELER");
        int type = sc.nextInt();
        if(type==1){
        vehicle.setVehicleType(VehicleType.TWO_WHEELER);}
        else if(type==2){
            vehicle.setVehicleType(VehicleType.FOUR_WHEELER);
        }
        ParkingLotService service = new ParkingLotService(parkingFloorRepository);
        ParkingController controller = new ParkingController(service, parkingLotRepository);
        Ticket ticket = controller.getParkingLot(lot.getId(), vehicle);
        System.out.println(ticket);
        Bill bill = controller.generateBill(lot.getId(), ticket);
        System.out.println(bill);
    }
}