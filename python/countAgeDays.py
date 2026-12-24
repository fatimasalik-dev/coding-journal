import datetime
def computeAgeDays(birthday, month, year):

    born = datetime.date(year, month, birthday)
    today = datetime.date.today()
    ageInDays = today - born
    return ageInDays.days
birthday = int(input("Enter your birthday:"))
month = int(input("what was your birth month: "))
year = int(input("enter your birth year:"))
print("You have lived for ", (computeAgeDays(birthday, month, year)), "days")

ageInDays = computeAgeDays(birthday, month, year)

ageinHours = ageInDays * 24
print("you have lived for", ageinHours, "hours")
ageInMinutes = ageinHours * 60
print("You have lived for", ageInMinutes, "mintues")
