package Pages;

import Utilities.GWD;
import org.openqa.selenium.support.PageFactory;

public class LeftNav extends  ParentPages{
    public LeftNav() {
        PageFactory.initElements(GWD.getDriver(),this);
    }
}
