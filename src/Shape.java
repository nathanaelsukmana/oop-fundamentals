 class Shape {
    int getCorner(){
        return 0;
    }
}

class Rectangle extends Shape{
    int getCorner(){
        return 4;
    }

    //super keyword for access parents attribute
    int getPartnerCorner(){
        return super.getCorner();
    }
}