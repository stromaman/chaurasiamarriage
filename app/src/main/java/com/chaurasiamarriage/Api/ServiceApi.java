package com.chaurasiamarriage.Api;


import com.chaurasiamarriage.Model.request.AboutMeModel;
import com.chaurasiamarriage.Model.request.AcceptedListModel;
import com.chaurasiamarriage.Model.request.AllowCallModel;
import com.chaurasiamarriage.Model.request.AreaRequestModel;
import com.chaurasiamarriage.Model.request.BannerModel;
import com.chaurasiamarriage.Model.request.CallTimingModel;
import com.chaurasiamarriage.Model.request.ChildNumberModel;
import com.chaurasiamarriage.Model.request.CountryRequest;
import com.chaurasiamarriage.Model.request.DailyRecommendationModel;
import com.chaurasiamarriage.Model.request.DeclinedListModel;
import com.chaurasiamarriage.Model.request.EmployedInListModel;
import com.chaurasiamarriage.Model.request.FAQModel;
import com.chaurasiamarriage.Model.request.FamilyDetailsModel;
import com.chaurasiamarriage.Model.request.FamilyOccupationModel;
import com.chaurasiamarriage.Model.request.FamilyStatusModel;
import com.chaurasiamarriage.Model.request.FamilyTypeModel;
import com.chaurasiamarriage.Model.request.FamilyValuesModel;
import com.chaurasiamarriage.Model.request.FriendStatus;
import com.chaurasiamarriage.Model.request.GalleryListModel;
import com.chaurasiamarriage.Model.request.GenerateOrderId;
import com.chaurasiamarriage.Model.request.GothraModel;
import com.chaurasiamarriage.Model.request.HeightModel;
import com.chaurasiamarriage.Model.request.IncomeRangeModel;
import com.chaurasiamarriage.Model.request.InterestListModel;
import com.chaurasiamarriage.Model.request.InterestReceivedListModel;
import com.chaurasiamarriage.Model.request.InterestSendListModel;
import com.chaurasiamarriage.Model.request.InterestStatusModel;
import com.chaurasiamarriage.Model.request.IsCuisineModel;
import com.chaurasiamarriage.Model.request.IsDressStyleModel;
import com.chaurasiamarriage.Model.request.IsFavBookModel;
import com.chaurasiamarriage.Model.request.IsFavMusicModel;
import com.chaurasiamarriage.Model.request.IsHobbiesModel;
import com.chaurasiamarriage.Model.request.IsInterestModel;
import com.chaurasiamarriage.Model.request.IsLanguagesModel;
import com.chaurasiamarriage.Model.request.IsSportsModel;
import com.chaurasiamarriage.Model.request.JustJoinedModel;
import com.chaurasiamarriage.Model.request.LoginDetailModel;
import com.chaurasiamarriage.Model.request.LoginModel;
import com.chaurasiamarriage.Model.request.MaritalStatusModel;
import com.chaurasiamarriage.Model.request.MatchOfTheDayModel;
import com.chaurasiamarriage.Model.request.MotherTongueModel;
import com.chaurasiamarriage.Model.request.NearbyUserListModel;
import com.chaurasiamarriage.Model.request.NotificationModel;
import com.chaurasiamarriage.Model.request.OccupationModel;
import com.chaurasiamarriage.Model.request.PackagesModel;
import com.chaurasiamarriage.Model.request.PaidMembersListModel;
import com.chaurasiamarriage.Model.request.PartnerPrefResponse;
import com.chaurasiamarriage.Model.request.PartnerPrefSearchModel;
import com.chaurasiamarriage.Model.request.PaymentModel;
import com.chaurasiamarriage.Model.request.PhoneBookModel;
import com.chaurasiamarriage.Model.request.ProfileAccessModel;
import com.chaurasiamarriage.Model.request.ProfileDetailsModel;
import com.chaurasiamarriage.Model.request.ProfileVisitorsModel;
import com.chaurasiamarriage.Model.request.ProfilepicModel;
import com.chaurasiamarriage.Model.request.ProfilesViewedModel;
import com.chaurasiamarriage.Model.request.QualificationModel;
import com.chaurasiamarriage.Model.request.RegistrationModel1;
import com.chaurasiamarriage.Model.request.RegistrationModel2;
import com.chaurasiamarriage.Model.request.RegistrationModel3;
import com.chaurasiamarriage.Model.request.RejectListModel;
import com.chaurasiamarriage.Model.request.ReligionDetailModel;
import com.chaurasiamarriage.Model.request.ReligionModel;
import com.chaurasiamarriage.Model.request.SaveLifeStyleModel;
import com.chaurasiamarriage.Model.request.SearchByIdModel;
import com.chaurasiamarriage.Model.request.SendImageModel;
import com.chaurasiamarriage.Model.request.SendInterestModel;
import com.chaurasiamarriage.Model.request.ShortlistedListModel;
import com.chaurasiamarriage.Model.request.SimilarInterestModel;
import com.chaurasiamarriage.Model.request.StateRequest;
import com.chaurasiamarriage.Model.request.SubCastModel;
import com.chaurasiamarriage.Model.request.SuccessStoriesModel;
import com.chaurasiamarriage.Model.request.UserCountModel;
import com.chaurasiamarriage.Model.request.VerifyMobileModel;
import com.chaurasiamarriage.Model.request.VerifyMobileModel2;
import com.chaurasiamarriage.Model.request.VerifyOtpModel;
import com.chaurasiamarriage.Model.response.GalleryResponse;
import com.chaurasiamarriage.Model.response.LifeStyleResponse;
import com.chaurasiamarriage.Model.response.PayStatusModel;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

public interface ServiceApi {

    @FormUrlEncoded
    @POST("state_list")
    Call<StateRequest> getStateList(@Field("country_id") String country_id);


    @FormUrlEncoded
    @POST("city_list")
    Call<AreaRequestModel> getAreaList(@Field("state_id") String stateId);

    @FormUrlEncoded
    @POST("country_list")
    Call<CountryRequest> getCountryList(@Field("state_id") String stateId);

    @FormUrlEncoded
    @POST("height_list")
    Call<HeightModel> getHeightList(@Field("state_id") String stateId);

    @FormUrlEncoded
    @POST("qualificationopt")
    Call<QualificationModel> getQualificationList(@Field("state_id") String stateId);

    @FormUrlEncoded
    @POST("employedin_optlist")
    Call<EmployedInListModel> getEmployedInList(@Field("state_id") String stateId);

    @FormUrlEncoded
    @POST("occupationopt")
    Call<OccupationModel> getOccupationList(@Field("state_id") String stateId);

    @FormUrlEncoded
    @POST("incomerange")
    Call<IncomeRangeModel> getIncomeList(@Field("state_id") String stateId);

    @FormUrlEncoded
    @POST("maritalstatus")
    Call<MaritalStatusModel> getMaritalStatus(@Field("state_id") String stateId);

    @FormUrlEncoded
    @POST("mothertongue")
    Call<MotherTongueModel> getMotherTongue(@Field("state_id") String stateId);

    @FormUrlEncoded
    @POST("religion")
    Call<ReligionModel> getReligion(@Field("state_id") String stateId);

    @FormUrlEncoded
    @POST("getreligiondetail")
    Call<ReligionDetailModel> getReligionDetail(@Field("religion_id") String religion_id);

    @FormUrlEncoded
    @POST("getsubcaste")
    Call<SubCastModel> getSubCast(@Field("caste_id") String caste_id);

    @FormUrlEncoded
    @POST("register_user")
   Call<RegistrationModel1> doRegistration1(@Field("reg_for") String reg_for,
                                                     @Field("gender") String gender,
                                                     @Field("height") String height,
                                                     @Field("reg_status") String reg_status,
                                                     @Field("dob") String dob,
                                                     @Field("country") String country,
                                                     @Field("state") String state,
                                                     @Field("city") String city,
                                                     @Field("pincode") String pincode,
                                                     @Field("id") String id);

    @FormUrlEncoded
    @POST("education")
    Call<RegistrationModel2> doRegistration2(@Field("reg_id") String reg_id,
                                             @Field("reg_status") String reg_status,
                                             @Field("high_edu_id") String high_edu_id,
                                             @Field("other_deg") String other_deg,
                                             @Field("employeed_id") String employeed_id,
                                             @Field("occupation_id") String occupation_id,
                                             @Field("income_id") String income_id,
                                             @Field("id") String id);

    @FormUrlEncoded
    @POST("social")
    Call<RegistrationModel3> doRegistration3(@Field("reg_id") String reg_id,
                                             @Field("reg_status") String reg_status,
                                             @Field("martial_status_id") String martial_status_id,
                                             @Field("have_children_id") String have_children_id,
                                             @Field("mother_tounge_id") String mother_tounge_id,
                                             @Field("religion_id") String religion_id,
                                             @Field("caste_id") String caste_id,
                                             @Field("subcaste_id") String subcaste_id,
                                             @Field("sect_id") String sect_id,
                                             @Field("jammat_id") String jammat_id,
                                             @Field("casteno_bar") String casteno_bar,
                                             @Field("horoscope_id") String horoscope_id,
                                             @Field("manglik_id") String manglik_id,
                                             @Field("id") String id);

    @FormUrlEncoded
    @POST("logindetail")
    Call<LoginDetailModel> doLoginDetail(@Field("firebase_token") String firebase_token,
                                         @Field("reg_id") String reg_id,
                                         @Field("reg_status") String reg_status,
                                         @Field("full_name") String full_name,
                                         @Field("email") String email,
                                         @Field("password") String password,
                                         @Field("name_visiblity") String name_visiblity,
                                         @Field("mobile") String mobile,
                                         @Field("contact_visiblity") String contact_visiblity,
                                         @Field("id") String id);

    @FormUrlEncoded
    @POST("verifymobile")
    Call<VerifyMobileModel> verifyMobile(@Field("mobile") String mobile);


    @FormUrlEncoded
    @POST("validateotp")
    Call<VerifyOtpModel> verifyOtp(@Field("mobile") String mobile,
                                   @Field("otp") String otp,
                                   @Field("reg_id") String reg_id,
                                   @Field("reg_status") String reg_status);

    @Multipart
    @POST("uploadprofilepic")
    Call<ProfilepicModel> ProfilePhoto(@Part("token") RequestBody token,
                                       @Part MultipartBody.Part profile_img);

    @FormUrlEncoded
    @POST("saveaboutyou")
    Call<AboutMeModel> getAboutMe(@Field("about") String about,
                                  @Field("token") String token);

    @FormUrlEncoded
    @POST("familystatus")
    Call<FamilyStatusModel> getFamilyStatus(@Field("state_id") String stateId);

    @FormUrlEncoded
    @POST("familytype")
    Call<FamilyTypeModel> getFamilyType(@Field("state_id") String stateId);

    @FormUrlEncoded
    @POST("familyvalue")
    Call<FamilyValuesModel> getFamilyValues(@Field("state_id") String stateId);

    @FormUrlEncoded
    @POST("familyoccupation")
    Call<FamilyOccupationModel> getFamilyOccupation(@Field("state_id") String stateId);

    @FormUrlEncoded
    @POST("childnolist")
    Call<ChildNumberModel> getChildNumber(@Field("state_id") String stateId);

    @FormUrlEncoded
    @POST("gotralist")
    Call<GothraModel> getGothra(@Field("state_id") String stateId);

    @FormUrlEncoded
    @POST("family")
    Call<FamilyDetailsModel> doFamilyDetails(@Field("token") String token,
                                             @Field("family_status") String family_status,
                                             @Field("family_type") String family_type,
                                             @Field("family_value") String family_value,
                                             @Field("family_income") String family_income,
                                             @Field("father_occupation") String father_occupation,
                                             @Field("mother_occupation") String mother_occupation,
                                             @Field("total_brother") String total_brother,
                                             @Field("brother_married") String brother_married,
                                             @Field("total_sister") String total_sister,
                                             @Field("sister_married") String sister_married,
                                             @Field("country") String country,
                                             @Field("state") String state,
                                             @Field("city") String city,
                                             @Field("gotra") String gotra);

    @FormUrlEncoded
    @POST("calltiming")
    Call<CallTimingModel> doCallTiming(@Field("token") String token,
                                       @Field("vcall_all") String vcall_all,
                                       @Field("vcall_one") String vcall_one,
                                       @Field("vtimefrom") String vtimefrom,
                                       @Field("vtimeto") String vtimeto,
                                       @Field("vidcall_all") String vidcall_all,
                                       @Field("vidcall_one") String vidcall_one,
                                       @Field("vidtime_from") String vidtime_from,
                                       @Field("vidtime_to") String vidtime_to);


    @FormUrlEncoded
    @POST("login")
    Call<LoginModel> doLogin(@Field("mobile") String mobile,
                             @Field("password") String password,
                             @Field("firebase_token") String firebase_token);

    @FormUrlEncoded
    @POST("profile_detail")
    Call<ProfileDetailsModel> doProfileDetails(@Field("token") String token);

    @FormUrlEncoded
    @POST("matchoftheday")
    Call<MatchOfTheDayModel> MatchOfTheDay(@Field("token") String token);

    @FormUrlEncoded
    @POST("dailyrecommendation")
    Call<DailyRecommendationModel> DailyRecommendation(@Field("token") String token);

    @FormUrlEncoded
    @POST("justjoined")
    Call<JustJoinedModel> JustJoined(@Field("token") String token);

    @FormUrlEncoded
    @POST("visitedlist")
    Call<ProfileVisitorsModel> ProfileVisitors(@Field("token") String token);


    @FormUrlEncoded
    @POST("whoviewedmyprof")
    Call<ProfilesViewedModel> ProfileViewed(@Field("token") String token);

    @FormUrlEncoded
    @POST("selectedprofile_detail")
    Call<ProfileDetailsModel> getSelectedProfileDetails(@Field("token") String token,
                                                        @Field("user_id") String user_id);

    @FormUrlEncoded
    @POST("ls_hobbies")
    Call<IsHobbiesModel> getHobbies(@Field("token") String token);

    @FormUrlEncoded
    @POST("ls_interests")
    Call<IsInterestModel> getInterest(@Field("token") String token);

    @FormUrlEncoded
    @POST("ls_favmusic")
    Call<IsFavMusicModel> getFavMusic(@Field("token") String token);

    @FormUrlEncoded
    @POST("ls_favbooks")
    Call<IsFavBookModel> getFavBooks(@Field("token") String token);

    @FormUrlEncoded
    @POST("ls_dressstyle")
    Call<IsDressStyleModel> getDressStyle(@Field("token") String token);

    @FormUrlEncoded
    @POST("ls_cuisine")
    Call<IsCuisineModel> getCuisine(@Field("token") String token);

    @FormUrlEncoded
    @POST("ls_sports")
    Call<IsSportsModel> getSports(@Field("token") String token);

    @FormUrlEncoded
    @POST("languagelist")
    Call<IsLanguagesModel> getLanguagesKnown(@Field("token") String token);

    @FormUrlEncoded
    @POST("lifestylesave")
    Call<SaveLifeStyleModel> saveLifestyle(@Field("token") String token,
                                           @Field("dietary_habits") String dietary_habits,
                                           @Field("drinking_habits") String drinking_habits,
                                           @Field("smoking_habits") String smoking_habits,
                                           @Field("opentopets") String opentopets,
                                           @Field("ownahouse") String ownahouse,
                                           @Field("owanacar") String owanacar,
                                           @Field("lang_speak") String lang_speak,
                                           @Field("foodicook") String foodicook,
                                           @Field("hobbies") String hobbies,
                                           @Field("interests") String interests,
                                           @Field("favmusic") String favmusic,
                                           @Field("favbooks") String favbooks,
                                           @Field("dress_style") String dress_style,
                                           @Field("sports") String sports,
                                           @Field("cuisine") String cuisine,
                                           @Field("movies") String movies,
                                           @Field("fav_read") String fav_read,
                                           @Field("tv_shows") String tv_shows,
                                           @Field("vacation_destination") String vacation_destination,
                                           @Field("blood_group") String blood_group);

    @FormUrlEncoded
    @POST("lifestyle_respo")
    Call<LifeStyleResponse> getLifeStyle(@Field("token") String token);

    @FormUrlEncoded
    @POST("partnerreferancessearch")
    Call<PartnerPrefSearchModel> partnerPrefSearch(@Field("token") String token,
                                                   @Field("min_age") String min_age,
                                                   @Field("max_age") String max_age,
                                                   @Field("religion") String religion,
                                                   @Field("seclist") String seclist,
                                                   @Field("jammatlist") String jammatlist,
                                                   @Field("castelist") String castelist,
                                                   @Field("min_height") String min_height,
                                                   @Field("max_height") String max_height,
                                                   @Field("mother_tongue") String mother_tongue,
                                                   @Field("min_income") String min_income,
                                                   @Field("max_income") String max_income,
                                                   @Field("country") String country,
                                                   @Field("state") String state,
                                                   @Field("city") String city,
                                                   @Field("all_profileorwithphoto") String all_profileorwithphoto,
                                                   @Field("manglik_status") String manglik_status,
                                                   @Field("diet") String diet,
                                                   @Field("education") String education,
                                                   @Field("occupation") String occupation,
                                                   @Field("income_range") String income_range,
                                                   @Field("about_partner") String about_partner );

    @FormUrlEncoded
    @POST("search_profile")
    Call<SearchByIdModel> getSearchById(@Field("epin") String epin,
                                        @Field("name") String name,
                                        @Field("token") String token);

    @FormUrlEncoded
    @POST("send_interest")
    Call<SendInterestModel> sendInterest(@Field("sender_token") String sender_token ,
                                         @Field("receiver_token") String receiver_token ,
                                         @Field("is_interest") String is_interest);

    @FormUrlEncoded
    @POST("decline_interest")
    Call<SendInterestModel> declineInterest(@Field("sender_token") String sender_token ,
                                            @Field("receiver_token") String receiver_token);

    @FormUrlEncoded
    @POST("interest_sendlist")
    Call<InterestSendListModel> InterestSentList(@Field("sender_token") String token);

    @FormUrlEncoded
    @POST("received_interestlist")
    Call<InterestReceivedListModel> InterestReceiveList(@Field("receiver_token") String token);

    @FormUrlEncoded
    @POST("interest_status")
    Call<InterestStatusModel> InterestStatus(@Field("sender_token") String sender_token ,
                                             @Field("receiver_id") String receiver_id);

    @FormUrlEncoded
    @POST("accept_interest")
    Call<SendInterestModel> acceptDeclineInterest(@Field("sender_token") String sender_token ,
                                                  @Field("receiver_token") String receiver_token ,
                                                  @Field("is_accept") String is_interest);

    @FormUrlEncoded
    @POST("shortlist")
    Call<SendInterestModel> shortlist(@Field("token") String token ,
                                      @Field("shortlist_id") String shortlist_id);

    @FormUrlEncoded
    @POST("shortlist_user")
    Call<ShortlistedListModel> ShortlistedList(@Field("token") String token);

    @FormUrlEncoded
    @POST("reject_user")
    Call<SendInterestModel> rejectUser(@Field("token") String token ,
                                       @Field("rejected_id") String rejected_id,
                                       @Field("reject_type") String reject_type);

    @FormUrlEncoded
    @POST("rejected_list")
    Call<RejectListModel> rejectList(@Field("token") String token ,
                                     @Field("reject_type") String reject_type);

    @FormUrlEncoded
    @POST("accepted_interestlist")
    Call<AcceptedListModel> AcceptedList(@Field("receiver_token") String receiver_token);

    @FormUrlEncoded
    @POST("cancelled_interest")
    Call<DeclinedListModel> cancelledList(@Field("token") String token);

    @Multipart
    @POST("add_stories")
    Call<SendInterestModel> addStory(@Part("token") RequestBody token,
                                     @Part("bride_name") RequestBody bride_name,
                                     @Part("groome_name") RequestBody groome_name,
                                     @Part("description") RequestBody description,
                                     @Part MultipartBody.Part image);

    @FormUrlEncoded
    @POST("stories_list")
    Call<SuccessStoriesModel> SucessStoriesList(@Field("token") String token);

    @FormUrlEncoded
    @POST("change_password")
    Call<SendInterestModel> changePassword(@Field("token") String token,
                                           @Field("old_password") String old_password,
                                           @Field("new_password") String new_password);

    @FormUrlEncoded
    @POST("delete_profile")
    Call<SendInterestModel> deleteProfile(@Field("token") String token);

    @FormUrlEncoded
    @POST("rating")
    Call<SendInterestModel> rating(@Field("token") String token,
                                   @Field("rating") String rating,
                                   @Field("message") String message);

    @FormUrlEncoded
    @POST("privacy_setting")
    Call<SendInterestModel> privacySetting(@Field("token") String token,
                                           @Field("contact_visiblity") String contact_visiblity,
                                           @Field("name_visiblity") String name_visiblity,
                                           @Field("vcall") String vcall,
                                           @Field("vidcall") String vidcall);

    @FormUrlEncoded
    @POST("calltiming")
    Call<CallTimingModel> doCallTimingUpdate(@Field("token") String token,
                                             @Field("vtimefrom") String vtimefrom,
                                             @Field("vtimeto") String vtimeto,
                                             @Field("vidtime_from") String vidtime_from,
                                             @Field("vidtime_to") String vidtime_to);

    @FormUrlEncoded
    @POST("similar_list")
    Call<SimilarInterestModel> SimilarList(@Field("token") String token,
                                           @Field("user_token") String user_token,
                                           @Field("salary") String salary,
                                           @Field("occupation") String occupation,
                                           @Field("gender") String gender);

    @FormUrlEncoded
    @POST("hide_profile")
    Call<SendInterestModel> hideProfile(@Field("token") String token,
                                        @Field("days") String days);

    @FormUrlEncoded
    @POST("report_problem")
    Call<SendInterestModel> reportProblem(@Field("token") String token,
                                          @Field("message") String message);

    @FormUrlEncoded
    @POST("packages")
    Call<PackagesModel> packages(@Field("token") String token);

    @FormUrlEncoded
    @POST("banner")
    Call<BannerModel> banner(@Field("token") String token);

    @FormUrlEncoded
    @POST("users_count")
    Call<UserCountModel> userCount(@Field("token") String token);

    @FormUrlEncoded
    @POST("mypreference")
    Call<PartnerPrefResponse> partnrePref(@Field("token") String token);

    @FormUrlEncoded
    @POST("verify_id")
    Call<SendInterestModel> verifyId(@Field("token") String token,
                                     @Field("id_proof") String id_proof,
                                     @Field("id_number") String id_number,
                                     @Field("name") String name);

    @FormUrlEncoded
    @POST("request_photo")
    Call<SendInterestModel> photoRequest(@Field("token") String token,
                                         @Field("receiver_token") String receiver_token);

    @FormUrlEncoded
    @POST("phonebook")
    Call<PhoneBookModel> phoneBook(@Field("token") String token);

    @FormUrlEncoded
    @POST("logout")
    Call<SendInterestModel> logout(@Field("token") String token);

    @FormUrlEncoded
    @POST("forgot_password")
    Call<VerifyMobileModel2> verifyMobileNumber(@Field("mobile") String mobile);

    @FormUrlEncoded
    @POST("verify_otp")
    Call<SendInterestModel> OtpVerification(@Field("mobile") String mobile,
                                            @Field("otp") String otp);

    @FormUrlEncoded
    @POST("update_password")
    Call<SendInterestModel> updatePassword(@Field("mobile") String mobile,
                                           @Field("password") String password);

    @FormUrlEncoded
    @POST("profile_access")
    Call<ProfileAccessModel> profileAccess(@Field("token") String token,
                                           @Field("profile_id") String profile_id);

    @FormUrlEncoded
    @POST("allow_call")
    Call<AllowCallModel> allowCall(@Field("token") String token,
                                   @Field("profile_token") String profile_token);

    @FormUrlEncoded
    @POST("generate_order")
    Call<GenerateOrderId> generateOrder(@Field("amount") int amount,
                                        @Field("user_id") String user_id,
                                        @Field("receipt_id") String receipt_id);

    @FormUrlEncoded
    @POST("payment_success")
    Call<SendInterestModel> paymentSuccess(@Field("user_id") String user_id,
                                           @Field("pay_id") String pay_id,
                                           @Field("order_id") String order_id,
                                           @Field("amount") String amount,
                                           @Field("remarks") String remarks);

    @FormUrlEncoded
    @POST("membership")
    Call<SendInterestModel> membership(@Field("token") String token,
                                       @Field("package_id") String package_id);

    @FormUrlEncoded
    @POST("receive_call")
    Call<SendInterestModel> calling(@Field("token") String token,
                                    @Field("receiver_token") String receiver_token,
                                    @Field("title") String title,
                                    @Field("message") String message,
                                    @Field("url") String url);

    @FormUrlEncoded
    @POST("membership_list")
    Call<PaidMembersListModel> membershipList(@Field("token") String token,
                                              @Field("gender") String gender);

    @FormUrlEncoded
    @POST("location_search")
    Call<NearbyUserListModel> NearByList(@Field("token") String token,
                                         @Field("state") String state,
                                         @Field("city") String city,
                                         @Field("gender") String gender);

    @Multipart
    @POST("send_images")
    Call<SendImageModel> sendImage(@Part("token") RequestBody token,
                                   @Part MultipartBody.Part img);

    @FormUrlEncoded
    @POST("notify_list")
    Call<NotificationModel> notification(@Field("token") String token);

    @FormUrlEncoded
    @POST("friend_status")
    Call<FriendStatus> friendStatus(@Field("token") String token,
                                    @Field("profile_token") String profile_token);

    @FormUrlEncoded
    @POST("send_interestlist")
    Call<InterestListModel> allInterestList(@Field("receiver_token") String token);

    @Multipart
    @POST("add_gallery")
    Call<GalleryResponse> addGallery(@Part("token") RequestBody token,
                                     @Part MultipartBody.Part profile_img,
                                     @Part("user_id") RequestBody user_id,
                                     @Part("type") RequestBody type);

    @FormUrlEncoded
    @POST("get_gallery")
    Call<GalleryListModel> galleryList(@Field("user_id") String user_id);

    @FormUrlEncoded
    @POST("delete_image")
    Call<GalleryResponse> deleteImage(@Field("id") String id);

    @FormUrlEncoded
    @POST("set_image")
    Call<GalleryResponse> setImage(@Field("id") String user_id,
                                   @Field("img") String img);

    @POST("faqlist")
    Call<FAQModel> FAQ();

    @FormUrlEncoded
    @POST("payment")
    Call<PaymentModel> payment(@Field("package_id") String package_id,
                               @Field("token") String token,
                               @Field("amount") String amount);

    @FormUrlEncoded
    @POST("payment_status")
    Call<PayStatusModel> payment_status(@Field("token") String token);

/*
    //Sendbird

    @POST("users")
    Call<SendbirdCreteResponse> createSendbirdUser(@Body SendbirdCreateRequest aa);

    @POST("push/gcm")
    Call<SendbirdDeviceTokenResponse> addSendbirdDeviceToken(@Body SendbirdDeviceTokenRequest aa);
*/


}


