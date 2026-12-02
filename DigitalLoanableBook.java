package model;
public final class DigitalLoanableBook extends LoanableBook {
    private final boolean licenseAvailable;
    public DigitalLoanableBook(int id,String title,String author,String category,int loanDays,String shelfNumber,boolean renewable,boolean licenseAvailable) {
        super(id,title,author,category,loanDays,shelfNumber,renewable);
        this.licenseAvailable=licenseAvailable;
    }
    public boolean isLicenseAvailable() { return licenseAvailable; }
    @Override public boolean canBeIssued() { return licenseAvailable && super.canBeIssued(); }
}
