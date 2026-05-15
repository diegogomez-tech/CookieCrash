public class Cookies {
        int count = 0;
        int cookiesPerClick = 1;


    void click(){
        count = count + cookiesPerClick;
    }

    void upgradeButton() {
        cookiesPerClick = cookiesPerClick*2;
    }

    public int getCount() {
        return count;
    }

    public int getCookiesPerClick() {
        return cookiesPerClick;
    }
}

