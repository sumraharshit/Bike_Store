package com.store.bikestore.mapper;


import com.store.bikestore.model.dto.OrdersDTO;
import com.store.bikestore.model.entities.Customers;
import com.store.bikestore.model.entities.Orders;
import com.store.bikestore.model.entities.Staffs;
import com.store.bikestore.model.entities.Stores;
import com.store.bikestore.repository.CustomersRepository;
import com.store.bikestore.repository.StaffsRepository;
import com.store.bikestore.repository.StoresRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

@Autowired
CustomersRepository customersRepository;

    @Autowired
    public StaffsRepository staffsRepository;

    @Autowired
   public StoresRepository storesRepository;

//    OrderMapper(CustomersRepository customersRepository, StaffsRepository staffsRepository,StoresRepository storesRepository){
//        this.customersRepository = customersRepository;
//        this.staffsRepository = staffsRepository;
//        this.storesRepository = storesRepository;
//    }

   public OrdersDTO toDto(Orders order){
       OrdersDTO orderDto = new OrdersDTO();
       orderDto.setCustomerId(order.getCustomers().getCustomerId());
       orderDto.setOrderStatus(order.getOrderStatus());
       orderDto.setOrderDate(order.getOrderDate());
       orderDto.setStaffId(order.getStaffs().getStaffId());
       orderDto.setShippedDate(order.getShippedDate());
       orderDto.setStoreId(order.getStores().getStoreId());
       orderDto.setRequiredDate(order.getRequiredDate());
//       orderDto.setOrderId(order.getOrderId());
       return orderDto;
   }

   public Orders toEntity(OrdersDTO ordersDTO, Customers customers,Staffs staffs, Stores stores){
        Orders orders = new Orders();

       orders.setOrderDate(ordersDTO.getOrderDate());
       orders.setOrderStatus(ordersDTO.getOrderStatus());
       orders.setShippedDate(ordersDTO.getShippedDate());
       orders.setRequiredDate(ordersDTO.getRequiredDate());
       orders.setCustomers(customers);
       orders.setStaffs(staffs);
       orders.setStores(stores);

       return orders;

   }
}
