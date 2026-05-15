package user_management_mvc;

import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.ShownBorders;
import org.nocrala.tools.texttablefmt.Table;
import practice_mvc_ums.model.User;
import user_management_mvc.model.dto.UserResponseDto;
import user_management_mvc.utils.APIResponseTemplate;

import java.util.Collections;
import java.util.List;

public class TableView {
    public static void displayTable(List<UserResponseDto> users){
        Table table = new Table(4, BorderStyle.UNICODE_HEAVY_BOX_WIDE, ShownBorders.ALL);

        String[] colName = {"UUID", "Name", "Email", "Profile"};
        // add column name
        for (String col : colName){
            table.addCell(col, new CellStyle(CellStyle.HorizontalAlign.center));
        }

        // set width for column
        for (int i =0 ; i< colName.length; i++){
            table.setColumnWidth(i, 10, 50);
        }

        // add data
        for (UserResponseDto user: users ){
            table.addCell(user.uuid());
            table.addCell(user.name());
            table.addCell(user.email());
            table.addCell(user.profile());
        }
        System.out.println(table.render());
    }
//    public static void displaySingle(APIResponseTemplate<UserResponseDto> user){
//        if (user  != null && user.getData(){
//            displayTable(Collections.singletonList(user));
//        }else {
//            System.out.println("❌ Cannot display: User is null.");
//        }
//    }
    public static void displaySingle(APIResponseTemplate<UserResponseDto> response) {
        if (response != null && response.data() != null) {
            displayTable(List.of(response.data()));
        } else {
            System.out.println("❌ No data found to display.");
        }
    }
}
